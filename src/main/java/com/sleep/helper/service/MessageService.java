package com.sleep.helper.service;

import com.sleep.helper.entity.Message;

import java.util.List;

public interface MessageService {

    boolean add(Message message);

    boolean reply(Long msgId, String reply);

    boolean delete(Long msgId);

    Message getById(Long msgId);

    List<Message> getByUserId(Long userId);

    List<Message> getAll();

    List<Message> search(String keyword);
}
