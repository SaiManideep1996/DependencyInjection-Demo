package com.example.di.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class EmailMessageService implements MessageService {
    @Override
    public String send(String to, String message) {
        return "Email sent to " + to + " with message: " + message;
    }
}
