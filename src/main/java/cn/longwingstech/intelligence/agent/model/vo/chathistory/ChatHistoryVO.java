package cn.longwingstech.intelligence.agent.model.vo.chathistory;

import cn.longwingstech.intelligence.agent.model.entity.App;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * app与对话历史
 * @TableName chat_history
 */
@Data
public class ChatHistoryVO {
    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 消息
     */
    private String message;

    /**
     * user/ai
     */
    private String messageType;

    /**
     * 应用id
     */
    private Long appid;


}