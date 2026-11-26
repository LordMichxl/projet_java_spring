package net.michel.ebankbot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Service
public class EbankAIAgent {
    private EbankAIAgent ebankAIAgent;

    public EbankAIAgent(EbankAIAgent ebankAIAgent){
        this.ebankAIAgent = ebankAIAgent;
    }
    @GetMapping("/chat")
    public String chat(@RequestParam(name = "query", defaultValue = "Bonjour")String query) {
        return ebankAIAgent.chat(query);
    }
}
