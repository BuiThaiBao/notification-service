package vn.vti.dtn2504.notificationservice.dto.request;


import lombok.*;

import java.util.Map;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SendNotificationRequest {

    private String sendTo;

    private String message;

    private String title;

    private String templateCode;

    private Map<String, Object> param;
}
