package cn.longwingstech.intelligence.agent.model.vo.app;

import cn.longwingstech.intelligence.agent.model.vo.chathistory.ChatHistoryVO;
import lombok.Data;

import java.util.List;

/**
 * 
 * @TableName app
 */
@Data
public class AppAndHistoryVO {
    /**
     * appid
     */
    private Long id;

    /**
     * 聊天标题
     */
    private String title;

    /**
     * 房间号ID
     */
    private String chatId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 聊天记录
     */
    private List<ChatHistoryVO> chatHistoryList;
}