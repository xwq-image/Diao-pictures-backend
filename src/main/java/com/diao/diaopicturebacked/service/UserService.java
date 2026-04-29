package com.diao.diaopicturebacked.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.diao.diaopicturebacked.model.dto.picture.PictureQueryRequest;
import com.diao.diaopicturebacked.model.dto.user.UserQueryRequest;
import com.diao.diaopicturebacked.model.entitty.Picture;
import com.diao.diaopicturebacked.model.entitty.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.diao.diaopicturebacked.model.vo.UserLoginVO;
import com.diao.diaopicturebacked.model.vo.UserVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
* @author xuweiqi
* @description 针对表【user(用户)】的数据库操作Service
* @createDate 2026-04-15 14:00:19
*/
public interface UserService extends IService<User> {


    /**
     * 用户注册
     *
     * @param username
     * @param password
     * @param checkPassword
     * @return 新用户的 id
     */
    long userRegister(String username, String password, String checkPassword);

    /**
     * 用户登录
     *
     * @param userAccount
     * @param userPassword
     * @param request
     * @return 脱敏后的用户
     */
    UserLoginVO userLogin(String userAccount, String userPassword, HttpServletRequest request);
    /**
     * 获取当前登录用户
     *
     * @param user
     * @return
     */
    UserLoginVO getLoginUserVo(User user);

    /**
     * 获取当前登录用户
     *
     * @param request
     * @return
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 用户注销
     *
     * @param request
     * @return
     */
    boolean userLogout(HttpServletRequest request);

    String getEncryptPassword(String password);

    /**
     * 获取脱敏后的用户
     *
     * @param user
     * @return
     */
    UserVO getUserVO(User user);
    /**
     * 获取脱敏后的用户列表
     *
     * @param userList
     * @return
     */
    List<UserVO> getUserVOList(List<User> userList);

    /**
     * 根据查询条件获取查询wrapper
     *
     * @param userQueryRequest
     * @return
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);


    /**
     * 是否为管理员
     *
     * @param user
     * @return
     */
    boolean isAdmin(User user);



}
