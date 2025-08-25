package cn.longwingstech.intelligence.agent.model.dto.user;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 用户信息表
 */
@TableName(value ="user")
@Data
public class UserLoginRequest {
    /**
     * 用户账号
     */
    private String username;

    /**
     * 密码
     */
    private String password;
}