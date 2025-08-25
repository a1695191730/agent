package cn.longwingstech.intelligence.agent.model.vo.user;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户信息表
 */
@Data
public class UserLoginVO {
    /**
     * 令牌
     */
    private String token;
    /**
     * 过期时间
     */
    private Long expireTime;
    /**
     * 用户信息
     */
    private UserVO user;


}