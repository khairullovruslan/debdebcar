package ru.itis.khairullovruslan.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.khairullovruslan.dto.ChatMessage;
import ru.itis.khairullovruslan.dto.ClientInfo;
import ru.itis.khairullovruslan.entity.MessageEntity;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.exception.UserNotFoundException;
import ru.itis.khairullovruslan.repository.MessageRepository;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.util.mapper.MessageMapper;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MessageService {
    private static final Logger log = LoggerFactory.getLogger(MessageService.class);
    private final MessageRepository messageRepository;
    private final MessageMapper messageMapper;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<ChatMessage> findByClientIdOrderByTimeAsc(Long clientId) {
        log.debug("Получение истории сообщений для клиента с ID: {}", clientId);
        return messageRepository.findByClientIdOrderByTimeAsc(clientId)
                .stream().map(messageMapper::toResponse).toList();
    }

    @Transactional
    public void save(ChatMessage message) {
        log.debug("Попытка сохранения сообщения от пользователя с ID: {}", message.getSenderId());
        
        if (message.getSenderId() == null) {
            log.error("Попытка сохранить сообщение без ID отправителя");
            throw new IllegalArgumentException("ID отправителя не может быть пустым");
        }

        Optional<UserEntity> user = userRepository.findById(message.getSenderId());
        if (user.isEmpty()) {
            log.error("Пользователь с ID {} не найден", message.getSenderId());
            throw new UserNotFoundException("Пользователь с id %s не найден".formatted(message.getSenderId()));
        }

        try {
            MessageEntity messageEntity = messageMapper.toEntity(message);
            messageEntity.setSender(user.get());
            messageEntity.setClientId(message.getClientId());
            messageRepository.save(messageEntity);
            log.debug("Сообщение успешно сохранено в базу данных");
        } catch (Exception e) {
            log.error("Ошибка при сохранении сообщения: {}", e.getMessage());
            throw new RuntimeException("Ошибка при сохранении сообщения", e);
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Set<Long> findDistinctSenderIdWithMessagesByRole() {
        return messageRepository.findDistinctSenderIdWithMessagesByRole("client");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public List<ClientInfo> findAllClientsInfo() {
        log.debug("Получение списка всех клиентов с их именами пользователей");
        Set<Long> clientIds = messageRepository.findDistinctSenderIdWithMessagesByRole("client");
        return clientIds.stream()
                .map(id -> userRepository.findById(id)
                        .map(user -> ClientInfo.builder()
                                .id(user.getId())
                                .username(user.getLogin())
                                .build())
                        .orElse(null))
                .filter(info -> info != null)
                .collect(Collectors.toList());
    }
}
