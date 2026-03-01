package org.sovon;

// Entry point of the application
public class IncidentScoreGenerator {

    public static void main(String[] args) {

        try {

            String inputFile = "incidents.csv";
            String outputFile = "incidents_scored.csv";

            CsvProcessor.process(inputFile, outputFile);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
