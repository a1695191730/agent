package cn.longwingstech.intelligence.agent.model.dto.user;

import lombok.Data;

@Data
public class UserUpdateRequest {

    /**
     * 用户账号
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;


    /**
     * 头像地址
     */
    private String avatar;

    /**
     * 密码
     */
    private String password;

    /**
     * 性别
     */
    private Integer sex;

    /**
     * 确认密码
     */
    private String checkPassword;

    /**
     * 手机号码
     */
    private String mobile;

    /**
     * 备注
     */
    private String remark;

    /**
     * 用户邮箱
     */
    private String email;
    /**
     * 验证码
     */
    private String code;

}
