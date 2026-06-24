package com.sleep.helper.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Admin {
    private Long adminId;
    private String username;
    private String password;
    private String name;
    private String tel;
    private Integer status;
    private Date createTime;
}
