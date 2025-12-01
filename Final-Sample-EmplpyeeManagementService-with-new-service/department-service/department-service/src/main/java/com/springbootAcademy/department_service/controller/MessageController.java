package com.springbootAcademy.department_service.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/message")
@RefreshScope
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class MessageController {

    @Value("${spring.root.message.sample}")
    private String message;

    @GetMapping
    public ResponseEntity<String> getMessage() {
        return ResponseEntity.ok(message);
    }
}
