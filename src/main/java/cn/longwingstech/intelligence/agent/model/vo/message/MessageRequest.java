package cn.longwingstech.intelligence.agent.model.vo.message;

import lombok.Data;

@Data
public class MessageRequest {
    private String name;
    private String phone;
    private String email;
    private String title;
    private String content;
}
