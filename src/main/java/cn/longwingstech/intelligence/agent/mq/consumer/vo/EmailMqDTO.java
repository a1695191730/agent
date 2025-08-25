package cn.longwingstech.intelligence.agent.mq.consumer.vo;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class EmailMqDTO {
    private String email;
    private String title;
    private String Content;

}
