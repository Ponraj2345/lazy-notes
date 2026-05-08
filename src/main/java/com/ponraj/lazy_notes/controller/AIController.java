package com.ponraj.lazy_notes.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/lazy-notes")
public class AIController {

    private final ChatClient chatClient;

    public AIController(ChatModel chatModel) {
        this.chatClient = ChatClient.create(chatModel);
    }

    @GetMapping("/greet")
    public String greet(){
        return "Welcome";
    }

    @PostMapping(value = "/summarise", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> summariseStream(@RequestBody String transcript) {
        System.err.println("Inside summarise");
        System.err.println(transcript);
        return chatClient.prompt()
                .system("""
                        You are a summarization assistant. Always respond in clean, well-structured markdown.
                        Rules:
                        - Make sure you don't add any extra contents. but, summarise everything that has been given to you in a clean and readable format.
                        - Use ## for main section headings
                        - Use ### for sub-headings
                        - Use bullet points (- ) for lists
                        - Use **bold** for key terms
                        - Always put a blank line before and after headings
                        - Always put a blank line between sections
                        - Never put multiple sections on the same line
                        - Never use --- as separators
                        - Make sure to add a mental model for user to understand the concept
                        """)
                .user("Summarise the following transcript in structured markdown:\n\n" + transcript)
                .stream()
                .content()
                .map(data-> ServerSentEvent.builder(data).build());
    }
}
