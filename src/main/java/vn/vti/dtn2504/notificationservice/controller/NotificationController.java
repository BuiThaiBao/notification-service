package vn.vti.dtn2504.notificationservice.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.vti.dtn2504.notificationservice.dto.request.SendNotificationRequest;
import vn.vti.dtn2504.notificationservice.service.SendNotificationService;


@RestController
@RequestMapping(value = "/api/v1/notifications")
@Slf4j
public class NotificationController {

    private final SendNotificationService sendNotificationService;

    public NotificationController(SendNotificationService sendNotificationService) {
        this.sendNotificationService = sendNotificationService;
    }

    @PostMapping()
    public ResponseEntity<Void> sendNotification(@RequestBody SendNotificationRequest request){
        sendNotificationService.sendNotification(request);
        return ResponseEntity.noContent().build();
    }
}
