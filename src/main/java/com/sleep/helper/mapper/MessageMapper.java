package com.sleep.helper.mapper;

import com.sleep.helper.entity.Message;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MessageMapper {

    int insert(Message message);

    int updateReply(@Param("msgId") Long msgId,
                     @Param("reply") String reply,
                     @Param("replyTime") String replyTime);

    int deleteById(@Param("msgId") Long msgId);

    Message selectById(@Param("msgId") Long msgId);

    List<Message> selectByUserId(@Param("userId") Long userId);

    List<Message> selectAll();

    List<Message> selectByKeyword(@Param("keyword") String keyword);
}
