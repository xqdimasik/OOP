package org.example.model;

public class Tweet {
    private GeoPoint location;
    private String text;
    private Double sentiment;
    private String data;

    public Tweet(GeoPoint location, String text, String data) {
        if (location == null) {
            throw new IllegalArgumentException("Location cannot be null");
        }
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }

        this.location = location;
        this.text = text;
        this.sentiment = null;
        this.data = data;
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
    public void setData(String data){
        this.data = data;
    }
    public String getData(){
        return data ;
    }

    public String toString(){
        return location.toString() + "\t" + text.toString() + "\t" + sentiment + data;

    }

}
