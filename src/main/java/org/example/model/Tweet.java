package org.example.model;

public class Tweet {
    private GeoPoint location;
    private String text;
    private Double sentiment;

    public Tweet(GeoPoint location, String text) {
        if (location == null) {
            throw new IllegalArgumentException("Location cannot be null");
        }
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }

        this.location = location;
        this.text = text;
        this.sentiment = null;
    }

    public GeoPoint getLocation() {
        return location;
    }
    public String getText() {
        return text;
    }
    public Double getSentiment() {
        return sentiment;
    }
    public void setSentiment(Double sentiment) {
        this.sentiment = sentiment;
    }

}
