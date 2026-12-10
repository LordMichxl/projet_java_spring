package net.michel.ebankbot.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class EbankChatbotController {

    private ChatClient chatClient;

    public EbankChatbotController(ChatClient.Builder chatClient, ChatMemory chatMemory,
                                  ToolCallbackProvider tools){
        this.chatClient = chatClient
                .defaultSystem("""
                Vous un assistant qui se charge de repondre aux question
                de L'utilisateur à propos des clients et comptes bancaires, en fonction du contexte fourni.
                Si aucun contexte n'est fourni, répond avec JE NE SAIS PAS
                """)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultTools(tools)
                .build();
    }
    @GetMapping(value="/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(@RequestParam(name = "query", defaultValue = "Bonjour")String query) {
        return chatClient.prompt(new Prompt(query))
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, "conversation-1"))
                .call()
                .content();
    }
    @GetMapping(value="/chatStream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chatStream(@RequestParam(name = "query", defaultValue = "Bonjour")String query) {
        return chatClient.prompt(new Prompt(query))
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, "conversation-1"))
                .stream()
                .content();
    }
}
