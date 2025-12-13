package com.webhook.service.controller;

import org.springframework.http.ResponseEntity;

public interface GithubController {

    public ResponseEntity<String> webhookReceived();
}
