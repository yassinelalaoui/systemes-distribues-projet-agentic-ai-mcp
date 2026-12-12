package ma.glsid.ebank.bot.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class EbankAgent {
    private static final String SYSTEM_PROMPT = """
            Tu es l'assistant de l'application EBank. Réponds en français, clairement et avec concision.
            Pour toute information sur les clients ou les comptes, utilise les outils métier disponibles.
            Ne prétends jamais qu'une opération a réussi si l'outil ne l'a pas confirmé.
            Si les outils ne fournissent pas l'information, indique que tu ne la connais pas.
            """;

    private final ChatClient chatClient;

    public EbankAgent(ChatClient.Builder builder, ToolCallbackProvider tools) {
        this.chatClient = builder
                .defaultSystem(SYSTEM_PROMPT)
                .defaultToolCallbacks(tools)
                .build();
    }

    public String chat(String query) {
        return chatClient.prompt().user(query).call().content();
    }
}
