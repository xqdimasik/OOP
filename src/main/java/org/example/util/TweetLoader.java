    package org.example.util;
    import java.io.IOException;
    import java.util.List;
    import org.example.model.GeoPoint;
    import  org.example.model.Tweet;
    import java.util.ArrayList;
    import java.io.FileReader;
    import java.io.BufferedReader;


    public class TweetLoader {
        public static List<Tweet> loaderTweets(String filename) {
            List<Tweet> tweets = new ArrayList<>();
            try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
                String line;
            while((line = reader.readLine()) != null){
            String[] parts = line.split("\t");
            String coordsStr = parts[0].replace("[","").replace("]","");
            String[] coords = coordsStr.split(",");
            GeoPoint location = new GeoPoint(Double.parseDouble(coords[0].trim()),Double.parseDouble(coords[1].trim()));
            String data = parts[2];
            String text =parts[3];
            Tweet tweet = new Tweet(location, text, data);
            tweets.add(tweet);

            }
            }catch (IOException e){
                e.printStackTrace();
            }
            return tweets;
        }


    }
