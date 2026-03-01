package org.sovon;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// Responsible for calling Hugging Face Zero-Shot model
public class HuggingFaceClient {

    private static final String TOKEN = "YOUR_HF_TOKEN";
    private static final String API_URL =
            "https://api-inference.huggingface.co/models/facebook/bart-large-mnli";

    private static final HttpClient client = HttpClient.newHttpClient();

    public static String analyze(String text) throws Exception {

        String body = """
        {
          "inputs": "%s",
          "parameters": {
            "candidate_labels": [
              "problem clearly described",
              "system component mentioned",
              "resolution action performed",
              "verification performed",
              "root cause identified",
              "preventive action provided",
              "vague closure"
            ]
          }
        }
        """.formatted(text.replace("\"", ""));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Authorization", "Bearer " + TOKEN)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
    }
}