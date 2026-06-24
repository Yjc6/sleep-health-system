package com.sleep.helper.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Message {
    private Long msgId;
    private Long userId;
    private String content;
    private Date msgTime;
    private String reply;
    private Date replyTime;
    private Integer status;
}
