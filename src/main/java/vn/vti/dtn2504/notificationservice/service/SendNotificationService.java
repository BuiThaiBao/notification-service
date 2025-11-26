package vn.vti.dtn2504.notificationservice.service;

import vn.vti.dtn2504.notificationservice.dto.request.SendNotificationRequest;

public interface SendNotificationService {
    void sendNotification(SendNotificationRequest request);
}
