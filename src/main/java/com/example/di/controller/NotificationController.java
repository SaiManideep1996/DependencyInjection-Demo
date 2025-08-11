package com.example.di.controller;

import com.example.di.service.MessageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

    private final MessageService messageService;

    public NotificationController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/notify")
    public String notify(@RequestParam String to, @RequestParam String msg) {
        return messageService.send(to, msg);
    }
}
