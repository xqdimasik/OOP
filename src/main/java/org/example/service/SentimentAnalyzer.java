package org.example.service;
import java.util.List;
import java.util.Arrays;
import  org.example.model.Tweet;
import java.util.Map;


public class SentimentAnalyzer {
    public static List<String> exctractWords(String text){
        String worlds = text;
        String lowerCaseWorlds = worlds.toLowerCase();
        String cleanText = lowerCaseWorlds.replaceAll("[^a-z]", " ") ;
        String[] fg= cleanText.split("\\s+");
       return Arrays.asList(fg);
    }

    public static Double analyzeSentiment(Tweet tweet, Map<String, Double> sentiments) {
        List<String> worlds = exctractWords(tweet.getText());
        double sum = 0;
        int count = 0;
        for (String word : worlds) {
            if (sentiments.containsKey(word)){
                sum += sentiments.get(word);
            }
        }
        if(count == 0){
            return null;
        }else{return sum/count;}


    }
}
