package com.restapi.store.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.restapi.store.service.SendbirdService;

@RestController
@RequestMapping("/api/sendbird")
public class SendbirdController {

    private final SendbirdService sendbirdService;

    public SendbirdController(SendbirdService sendbirdService) {
        this.sendbirdService = sendbirdService;
    }

    @GetMapping("/messages")
    public ResponseEntity<String> getMessages(
        @RequestParam String channelUrl,
        @RequestParam(defaultValue = "20") int limit,
        @RequestParam(required = false) String token
    ) {
        return sendbirdService.getChannelMessages(channelUrl, limit, token);
    }
}

