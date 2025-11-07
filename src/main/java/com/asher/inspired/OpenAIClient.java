package com.yourname.yourmod;

import okhttp3.*;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class OpenAIClient {
    private static final String API_URL = "https://api.openai.com/v1/chat/completions";
    private static final String API_KEY = Config.OPENAI_API_KEY; // Store securely!
    private final OkHttpClient client;
    private final Gson gson;
    
    public OpenAIClient() {
        this.client = new OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build();
        this.gson = new Gson();
    }
    
    public CardRankingResponse getCardRankings(String deck, List<String> cardChoices) {
        String prompt = buildPrompt(deck, cardChoices);
        
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("model", "gpt-4o-mini"); // or gpt-3.5-turbo
        
        JsonArray messages = new JsonArray();
        JsonObject message = new JsonObject();
        message.addProperty("role", "user");
        message.addProperty("content", prompt);
        messages.add(message);
        requestBody.add("messages", messages);
        
        Request request = new Request.Builder()
            .url(API_URL)
            .header("Authorization", "Bearer " + API_KEY)
            .header("Content-Type", "application/json")
            .post(RequestBody.create(
                requestBody.toString(), 
                MediaType.parse("application/json")
            ))
            .build();
        
        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                String responseBody = response.body().string();
                return parseResponse(responseBody, cardChoices);
            } else {
                // Handle error
                return null;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private String buildPrompt(String deck, List<String> cardChoices) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("You are analyzing Slay the Spire card choices. ");
        prompt.append("Current deck: ").append(deck).append("\n\n");
        prompt.append("Card choices:\n");
        for (int i = 0; i < cardChoices.size(); i++) {
            prompt.append((i + 1)).append(". ").append(cardChoices.get(i)).append("\n");
        }
        prompt.append("\nRank these cards from best to worst for this deck. ");
        prompt.append("For each card, provide:\n");
        prompt.append("1. Rank (1=best, 2=middle, 3=worst)\n");
        prompt.append("2. Brief explanation (1-2 sentences)\n");
        prompt.append("Format your response as JSON with this structure:\n");
        prompt.append("{\"rankings\": [{\"cardName\": \"Card Name\", \"rank\": 1, \"explanation\": \"...\"}]}");
        return prompt.toString();
    }
    
    private CardRankingResponse parseResponse(String jsonResponse, List<String> cardChoices) {
        // Parse JSON response and create CardRankingResponse objects
        // Implementation depends on OpenAI's response format
        return new CardRankingResponse();
    }
}