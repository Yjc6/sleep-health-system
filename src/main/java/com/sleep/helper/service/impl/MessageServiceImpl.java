package com.sleep.helper.service.impl;

import com.sleep.helper.entity.Message;
import com.sleep.helper.mapper.MessageMapper;
import com.sleep.helper.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageMapper messageMapper;

    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Override
    public boolean add(Message message) {
        message.setMsgTime(new Date());
        message.setStatus(0);
        return messageMapper.insert(message) > 0;
    }

    @Override
    public boolean reply(Long msgId, String reply) {
        String replyTime = sdf.format(new Date());
        return messageMapper.updateReply(msgId, reply, replyTime) > 0;
    }

    @Override
    public boolean delete(Long msgId) {
        return messageMapper.deleteById(msgId) > 0;
    }

    @Override
    public Message getById(Long msgId) {
        return messageMapper.selectById(msgId);
    }

    @Override
    public List<Message> getByUserId(Long userId) {
        return messageMapper.selectByUserId(userId);
    }

    @Override
    public List<Message> getAll() {
        return messageMapper.selectAll();
    }

    @Override
    public List<Message> search(String keyword) {
        return messageMapper.selectByKeyword(keyword);
    }
}
