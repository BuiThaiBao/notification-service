package vn.vti.dtn2504.notificationservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitMQConfig {

    @Value("${queue.notification.queue}")
    private String queueName;

    @Value("${queue.notification.exchange}")
    private String exchangeName;

    /**
     * Tạo một bean cho hàng đợi thông báo (notification queue).
     * Hàng đợi này được cấu hình là 'durable', có nghĩa là nó sẽ tồn tại sau khi RabbitMQ khởi động lại.
     *
     * @return Một đối tượng Queue.
     */
    @Bean
    public Queue notificationQueue() {
        return new Queue(queueName, true); // durable = true
    }

    /**
     * Tạo một bean cho topic exchange.
     * Topic exchange định tuyến các tin nhắn đến các hàng đợi dựa trên sự khớp mẫu của routing key.
     *
     * @return Một đối tượng TopicExchange.
     */
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchangeName);
    }

    /**
     * Tạo một liên kết (binding) giữa hàng đợi thông báo và topic exchange.
     * Routing key "event.#" có nghĩa là hàng đợi này sẽ nhận tất cả các tin nhắn
     * có routing key bắt đầu bằng "event.".
     *
     * @param notificationQueue Hàng đợi thông báo.
     * @param exchange Topic exchange.
     * @return Một đối tượng Binding.
     */
    @Bean
    public Binding binding(Queue notificationQueue, TopicExchange exchange) {
        return BindingBuilder.bind(notificationQueue).to(exchange).with("event.#");
    }

    /**
     * Tạo một bean MessageConverter để chuyển đổi các đối tượng Java thành và từ định dạng JSON.
     * Điều này cho phép gửi và nhận các đối tượng POJO trực tiếp với RabbitMQ.
     *
     * @return Một đối tượng MessageConverter.
     */
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * Cấu hình container factory cho các trình lắng nghe RabbitMQ.
     * Factory này được sử dụng để tạo các container lắng nghe xử lý các tin nhắn đến.
     * Nó được cấu hình để sử dụng JSON message converter và xử lý tin nhắn đồng thời.
     *
     * @param connectionFactory Factory kết nối RabbitMQ.
     * @return Một SimpleRabbitListenerContainerFactory đã được cấu hình.
     */
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);

        // Sử dụng JSON converter đã được định nghĩa ở trên.
        factory.setMessageConverter(jsonMessageConverter());

        // Cấu hình số lượng consumer đồng thời để tăng tốc độ xử lý.
        factory.setConcurrentConsumers(3);
        factory.setMaxConcurrentConsumers(5);

        return factory;
    }
}
