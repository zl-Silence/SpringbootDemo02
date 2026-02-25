package com.zhaoliang.test.mapper;

import com.zhaoliang.test.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("select * from `user` where id = #{id}")
    public User selectUserById(Integer id);

}
