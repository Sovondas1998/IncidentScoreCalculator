package org.sovon;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

// Converts Hugging Face JSON response into WHAT/HOW score
public class ScoreCalculator {

    private static final double THRESHOLD = 0.60;

    public static ScoreResult calculate(String jsonResponse) throws Exception {

        int whatScore = 0;
        int howScore = 0;

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(jsonResponse);

        JsonNode labels = root.get("labels");
        JsonNode scores = root.get("scores");

        for (int i = 0; i < labels.size(); i++) {

            String label = labels.get(i).asText();
            double confidence = scores.get(i).asDouble();

            if (confidence < THRESHOLD) continue;

            switch (label) {

                // WHAT signals
                case "problem clearly described" -> whatScore += 2;
                case "system component mentioned" -> whatScore += 1;

                // HOW signals
                case "resolution action performed" -> howScore += 2;
                case "verification performed" -> howScore += 1;
                case "root cause identified" -> howScore += 2;
                case "preventive action provided" -> howScore += 3;

                case "vague closure" -> {
                    whatScore = 0;
                    howScore = 0;
                }
            }
        }

        return new ScoreResult(whatScore, howScore);
    }
}