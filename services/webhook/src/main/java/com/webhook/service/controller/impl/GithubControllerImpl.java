package com.webhook.service.controller.impl;

import com.webhook.service.controller.GithubController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GithubControllerImpl implements GithubController {
    /**
     * @return
     */
    @Override
    @PostMapping("/webhook/github")
    public ResponseEntity<String> webhookReceived() {
        return ResponseEntity.ok("WebHook Recevied");
    }
}
