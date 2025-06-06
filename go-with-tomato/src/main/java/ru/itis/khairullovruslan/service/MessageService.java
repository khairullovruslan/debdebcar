package ru.itis.khairullovruslan.service;

import ru.itis.khairullovruslan.dto.ChatMessage;
import ru.itis.khairullovruslan.dto.ClientInfo;

import java.util.List;
import java.util.Set;

public interface MessageService {
    List<ChatMessage> findByClientIdOrderByTimeAsc(Long clientId);

    void save(ChatMessage message);


    List<ClientInfo> findAllClientsInfo();
}
