package vn.vti.dtn2504.notificationservice.service.Impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.vti.dtn2504.notificationservice.dto.request.SendNotificationRequest;
import vn.vti.dtn2504.notificationservice.service.SendNotificationService;



@Service
@Slf4j
public class SendNotificationServiceImpl implements SendNotificationService {

    @Override
    public void sendNotification(SendNotificationRequest request) {
        log.info("Đã nhận được yêu cầu gửi thông báo: {}", request);
        log.debug("Hiện tại, chỉ ghi lại yêu cầu. Không có hành động gửi nào được thực hiện trong dịch vụ này.");
    }
}
