package com.feedback.util;

public class SentimentAnalyzer {

    public static String analyze(String text) {

        text = text.toLowerCase();

        if(text.contains("slow") || text.contains("bad") || text.contains("crash")){
            return "NEGATIVE";
        }


        if(text.contains("nice") || text.contains("great") || text.contains("fast")){
            return "BEST";
        }


        if(text.contains("awesome") || text.contains("best") || text.contains("excellent")){
            return "GOOD";
        }

        if(text.contains("could be") || text.contains("should be") || text.contains("can be")){
            return "NEUTRAL";
        }


        return text;
    }
}