package com.sleep.helper.mapper;

import com.sleep.helper.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {

    User selectByUsername(@Param("username") String username);

    User selectById(@Param("userId") Long userId);

    List<User> selectAll();

    List<User> selectByKeyword(@Param("keyword") String keyword);

    int insert(User user);

    int updateById(User user);

    int updatePassword(@Param("userId") Long userId, @Param("password") String password);

    int updateStatus(@Param("userId") Long userId, @Param("status") Integer status);
}
