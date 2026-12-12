package ma.glsid.ebank.bot.web;

import ma.glsid.ebank.bot.agent.EbankAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
    private final EbankAgent agent;

    public ChatController(EbankAgent agent) {
        this.agent = agent;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam(defaultValue = "Bonjour") String query,
                       @RequestParam(defaultValue = "web-default") String conversationId) {
        return agent.chat(query, conversationId);
    }
}
