package com.zhaoliang.test.service.UserServiceImpl;

import com.zhaoliang.test.mapper.UserMapper;
import com.zhaoliang.test.pojo.User;
import com.zhaoliang.test.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }


    @Override
    public User selectUserById(Integer id) {
        return userMapper.selectUserById(id);
    }
}
