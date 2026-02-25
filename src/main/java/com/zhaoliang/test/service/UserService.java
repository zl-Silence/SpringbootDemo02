package com.zhaoliang.test.service;

import com.zhaoliang.test.pojo.User;
import org.springframework.stereotype.Service;

public interface UserService {

    public User selectUserById(Integer id);

}
