package ru.itis.khairullovruslan.controllers.mvc;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import ru.itis.khairullovruslan.dto.ChatMessage;
import ru.itis.khairullovruslan.dto.ClientInfo;
import ru.itis.khairullovruslan.service.MessageService;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@RequiredArgsConstructor
@Controller
public class ChatWebSocketController {
    private static final Logger log = LoggerFactory.getLogger(ChatWebSocketController.class);
    private final SimpMessagingTemplate messagingTemplate;
    private final MessageService messageService;

    @MessageMapping("/support/{clientId}")
    @SendTo("/topic/support/{clientId}")
    public ChatMessage sendMessage(@DestinationVariable("clientId") Long clientId, @Payload ChatMessage message) {
        log.debug("Получено сообщение для клиента с ID: {}", clientId);
        message.setTime(LocalDateTime.now());
        message.setClientId(clientId);
        messageService.save(message);
        log.debug("Сообщение успешно обработано и сохранено");
        return message;
    }

    @MessageMapping("/support/history/{clientId}")
    @SendTo("/topic/support/history/{clientId}")
    public List<ChatMessage> getHistory(
            @DestinationVariable("clientId") Long clientId) {
        log.debug("Запрос истории сообщений для клиента с ID: {}", clientId);
        return messageService.findByClientIdOrderByTimeAsc(clientId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @MessageMapping("/support/clients")
    @SendTo("/topic/support/clients")
    public List<ClientInfo> getClients() {
        log.debug("Запрос списка всех клиентов");
        return messageService.findAllClientsInfo();
    }
} 