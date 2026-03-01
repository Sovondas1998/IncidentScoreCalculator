package org.sovon;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

// Handles CSV reading and writing
public class CsvProcessor {

    public static void process(String input, String output) throws Exception {

        Map<String, ScoreResult> cache = new HashMap<>();

        try (CSVReader reader = new CSVReader(new FileReader(input));
             CSVWriter writer = new CSVWriter(new FileWriter(output))) {

            String[] header = reader.readNext();

            String[] newHeader = new String[header.length + 3];
            System.arraycopy(header, 0, newHeader, 0, header.length);

            newHeader[header.length] = "WHAT_SCORE";
            newHeader[header.length + 1] = "HOW_SCORE";
            newHeader[header.length + 2] = "FINAL_SCORE";

            writer.writeNext(newHeader);

            String[] row;

            while ((row = reader.readNext()) != null) {

                String shortDesc = getColumn(row, header, "short description");
                String closeNote = getColumn(row, header, "close notes");

                String combined =
                        "Short description: " + TextCleaner.clean(shortDesc) +
                                " Close notes: " + TextCleaner.clean(closeNote);

                ScoreResult result;

                if (cache.containsKey(combined)) {
                    result = cache.get(combined);
                } else {
                    String response = HuggingFaceClient.analyze(combined);
                    result = ScoreCalculator.calculate(response);
                    cache.put(combined, result);
                }

                String[] newRow = new String[row.length + 3];
                System.arraycopy(row, 0, newRow, 0, row.length);

                newRow[row.length] = String.valueOf(result.whatScore());
                newRow[row.length + 1] = String.valueOf(result.howScore());
                newRow[row.length + 2] = String.valueOf(result.finalScore());

                writer.writeNext(newRow);
            }
        }

        System.out.println("✅ Scoring completed successfully.");
    }

    private static String getColumn(String[] row, String[] header, String columnName) {

        for (int i = 0; i < header.length; i++) {
            if (header[i].equalsIgnoreCase(columnName)) {
                return row[i] == null ? "" : row[i];
            }
        }
        return "";
    }
}