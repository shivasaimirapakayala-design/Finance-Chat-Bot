package com.example;

import org.springframework.stereotype.Service;
import com.ibm.watsonx.ai.WatsonXAI;
import com.ibm.watsonx.ai.models.GenerationRequest;
import com.ibm.watsonx.ai.models.GenerationResponse;

@Service
public class GraniteService {
    private final WatsonXAI client;

    public GraniteService() {
        String apiKey = System.getenv("WATSONX_API_KEY");
        String url = System.getenv("WATSONX_URL");

        client = WatsonXAI.builder()
                .apiKey(apiKey)
                .serviceUrl(url)
                .build();
    }

    public String generateReply(String prompt) {
        GenerationRequest request = GenerationRequest.builder()
                .modelId("ibm/granite-13b-chat-v2")
                .input(prompt)
                .maxTokens(200)
                .temperature(0.7)
                .build();

        GenerationResponse response = client.generate(request);
        return response.getResults().get(0).getGeneratedText();
    }
}
