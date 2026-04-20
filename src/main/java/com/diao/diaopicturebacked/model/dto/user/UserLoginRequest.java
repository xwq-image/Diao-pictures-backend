package com.diao.diaopicturebacked.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * @return
 */
@Data
public class UserLoginRequest  implements Serializable {


    private static final long serialVersionUID = 3591429433076500500L;
    /**
     * 账号
     */
    private String userAccount;
    /**
     *密码
     */
    private String userPassword;
}
