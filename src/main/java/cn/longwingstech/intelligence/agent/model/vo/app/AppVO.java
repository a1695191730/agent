package cn.longwingstech.intelligence.agent.model.vo.app;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 
 * @TableName app
 */
@Data
public class AppVO {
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
}