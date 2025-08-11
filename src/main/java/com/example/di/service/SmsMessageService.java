package com.example.di.service;

import org.springframework.stereotype.Service;

@Service
public class SmsMessageService implements MessageService {
    @Override
    public String send(String to, String message) {
        return "SMS sent to " + to + " with message: " + message;
    }
}
