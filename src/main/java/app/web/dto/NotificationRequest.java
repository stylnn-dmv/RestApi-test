package app.web.dto;


import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class NotificationRequest {

    private String userId;
    private String subject;
    private String body;
}
