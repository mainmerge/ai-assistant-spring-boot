package org.example.aiassistant;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatCompletion;
import com.openai.models.ChatCompletionCreateParams;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final OpenAIClient client;

    public AiService() {
        this.client = OpenAIOkHttpClient.builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .build();
    }

    public String ask(String userMessage) {

        ChatCompletionCreateParams params =
                ChatCompletionCreateParams.builder()
                        .model("gpt-4o")
                        .addUserMessage(userMessage)
                        .build();

        ChatCompletion completion =
                client.chat().completions().create(params);

        return completion.choices()
                .get(0)
                .message()
                .content()
                .orElseThrow();
    }
}