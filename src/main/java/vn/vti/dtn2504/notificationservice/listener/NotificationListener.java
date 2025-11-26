package vn.vti.dtn2504.notificationservice.listener;


import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import vn.vti.dtn2504.notificationservice.dto.request.SendNotificationRequest;
import vn.vti.dtn2504.notificationservice.service.EmailService;

import javax.management.Notification;
import java.util.Map;

/**
 * Lớp này hoạt động như một trình lắng nghe (listener) cho hàng đợi thông báo (notification queue).
 * Nó nhận các yêu cầu gửi thông báo từ RabbitMQ và xử lý chúng.
 */
@Component
@Slf4j
public class NotificationListener {
    private final EmailService emailService;

    public NotificationListener(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Phương thức này nhận các yêu cầu gửi thông báo từ hàng đợi RabbitMQ.
     *
     * @param request Đối tượng yêu cầu gửi thông báo chứa thông tin cần thiết để gửi thông báo.
     */
    @RabbitListener(
            queues = "${queue.notification.queue}"
    )
    public void receiveNotification(SendNotificationRequest request) {

        log.info("Nhận yêu cầu gửi thông báo: {}", request.getTemplateCode());

        if (request.getTemplateCode() == null) {
            log.warn("⚠️ TemplateCode bị NULL, bỏ qua tin nhắn này.");
            return;
        }

        log.info("Bắt đầu xử lý yêu cầu gửi thông báo cho template code: {}", request.getTemplateCode());

        if("NEW_ORDER_EVENT".equals(request.getTemplateCode())){
            log.info("Đang gửi email thông báo đơn hàng mới đến: {}", request.getSendTo());
            emailService.sendHtmlEmail(
                    request.getSendTo(),
                    request.getTitle(),
                    "order-success",
                    request.getParam()
            );
            log.info("Đã gửi email thông báo đơn hàng mới thành công.");
        } else if ("WELCOME_EMAIL".equals(request.getTemplateCode())) {
            log.info("Đang gửi email chào mừng đến: {}", request.getSendTo());

            emailService.sendHtmlEmail(
                    request.getSendTo(),
                    request.getTitle(),
                    "welcome-user",
                    request.getParam()
            );
            log.info("Đã gửi email chào mừng thành công.");
        } else {
            log.warn("Không nhận dạng được template code: {}", request.getTemplateCode());
        }


    }

}
