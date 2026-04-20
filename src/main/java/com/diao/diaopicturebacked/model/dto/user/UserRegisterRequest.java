package com.diao.diaopicturebacked.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * @return
 */
@Data
public class UserRegisterRequest implements Serializable {

    private static final long serialVersionUID = -5671051143435235775L;

    /**
     * 账号
     */
    private String userAccount;
    /**
     *密码
     */
    private String userPassword;
    /**
     * 二次确认面密码
     */
    private String checkPassword;
}
