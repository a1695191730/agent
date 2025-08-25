package cn.longwingstech.intelligence.agent.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName app
 */
@TableName(value ="app")
@Data
public class App {
    /**
     * appid
     */
    @TableId(type = IdType.AUTO)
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
     * 创建者
     */
    private String creator;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private String updater;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 是否删除
     */
    private Boolean deleted;

    /**
     * 租户编号
     */
    private Long tenantId;
}