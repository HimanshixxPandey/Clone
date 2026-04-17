package com.springboot.project.clone.Entity;


import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Builder
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessage {
    Long id;
    ChatSesssion chatSesssion;
    String toolCall;
    String content;
    Integer tokenUsed;
    Instant createdAt;

}
