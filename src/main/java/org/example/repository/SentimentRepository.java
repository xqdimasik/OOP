package org.example.repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class SentimentRepository {
    private final String sentimentFileName = "sentiments.csv";

    public Map<String, Double> loadSentiment() {
        Map<String, Double> sentimentMap = new HashMap<>();
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(sentimentFileName);
        if(inputStream == null){
            throw new RuntimeException("File not found");
        }
       try(BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))){
        String line;
        while((line = reader.readLine()) != null){
            if(line.isBlank()){
                continue;
            }
            String[] parts = line.split(",");
            if(parts.length != 2){
                continue;
            }
            String word = parts[0].trim().toLowerCase();
            Double value = Double.parseDouble(parts[1].trim());
            sentimentMap.put(word, value);
        }
       }catch (IOException e){
           throw new RuntimeException("Error reading file");
       }
        return sentimentMap;
    }
}

