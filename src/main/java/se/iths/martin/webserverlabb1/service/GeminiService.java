package se.iths.martin.webserverlabb1.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    Client client = new Client();

    public String geminiAnswer(String prompt) {
        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3-flash-preview",
                        prompt,
                        null);
        return response.text();
    }
}
