package com.diao.diaopicturebacked.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import generator.domain.User;
import com.diao.diaopicturebacked.service.UserService;
import com.diao.diaopicturebacked.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author xuweiqi
* @description 针对表【user(用户)】的数据库操作Service实现
* @createDate 2026-04-15 14:00:19
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

}




