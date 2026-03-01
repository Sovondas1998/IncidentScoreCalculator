package org.sovon;

// Responsible for cleaning text before sending to Hugging Face
public class TextCleaner {

    public static String clean(String text) {

        if (text == null) return "";

        return text
                .replaceAll("\\n", " ")
                .replaceAll("NA", "")
                .replaceAll("\\s+", " ")
                .trim();
    }
}
