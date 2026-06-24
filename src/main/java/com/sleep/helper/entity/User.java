package com.sleep.helper.entity;

import lombok.Data;
import java.util.Date;

@Data
public class User {
    private Long userId;
    private String username;
    private String password;
    private String nickname;
    private String sex;
    private Integer age;
    private Double height;
    private Double weight;
    private String tel;
    private String email;
    private String avatar;
    private Double targetSleep;
    private Integer status;
    private Date createTime;
    private Date updateTime;
}
