package com.sleep.helper.mapper;

import com.sleep.helper.entity.Admin;
import org.apache.ibatis.annotations.Param;

public interface AdminMapper {

    Admin selectByUsername(@Param("username") String username);

    Admin selectById(@Param("adminId") Long adminId);
}
