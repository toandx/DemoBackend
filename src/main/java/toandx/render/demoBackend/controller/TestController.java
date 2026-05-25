package toandx.render.demoBackend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import toandx.render.demoBackend.dto.ChatMessage;

@RestController
@RequestMapping("/test")
public class TestController {
    @Autowired
    private SimpMessagingTemplate msgTemplate;

    @GetMapping("/ping")
    public String ping() {
        return "OK!";
    }

    @PostMapping("/chat")
    public String sendMessage(@RequestBody ChatMessage chatMessage) {
        // broadcast to all clients
        msgTemplate.convertAndSend(
                "/topic/chat",
                chatMessage
        );
        return "Sent message";
    }
}
