package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itis.khairullovruslan.dto.ChatMessage;
import ru.itis.khairullovruslan.service.MessageService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/support")
public class ChatRestController {

    private final MessageService messageService;

    @GetMapping("/history/{clientId}")
    public List<ChatMessage> getHistory(@PathVariable("clientId") Long clientId) {
        return messageService.findByClientIdOrderByTimeAsc(clientId);
    }
}