package vn.vti.dtn2504.notificationservice.service;


import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;

    public void sendHtmlEmail(String to, String subject, String templateName, Map<String, Object> properties) {
        log.info("Chuẩn bị gửi email HTML tới '{}' với chủ đề '{}' sử dụng mẫu '{}'", to, subject, templateName);
        try {

            Context context = new Context();
            context.setVariables(properties);
            log.debug("Các biến được truyền vào mẫu: {}", properties);


            String htmlBody = templateEngine.process(templateName, context);
            log.debug("Nội dung HTML được tạo thành công.");


            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED, StandardCharsets.UTF_8.name());


            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlBody, true);
            log.info("Đã cấu hình xong email, chuẩn bị gửi...");

            // Gửi email.
            mailSender.send(message);
            log.info("✅ Gửi email thành công đến: {}", to);

        } catch (MessagingException e) {
            log.error("Lỗi khi gửi email đến {}: {}", to, e.getMessage());
        }
    }
}
