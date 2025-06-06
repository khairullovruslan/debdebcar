package ru.itis.khairullovruslan.util.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.itis.khairullovruslan.dto.ChatMessage;
import ru.itis.khairullovruslan.entity.MessageEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MessageMapper {

    @Mapping(target = "senderId", source = "sender.id")
    @Mapping(target = "senderUsername", source = "sender.login")
    ChatMessage toResponse(MessageEntity message);

    @Mapping(target = "sender", ignore = true)
    MessageEntity toEntity(ChatMessage message);
}
