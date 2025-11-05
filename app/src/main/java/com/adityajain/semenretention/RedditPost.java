package com.adityajain.semenretention;

public class RedditPost {
    private String title;
    private String selftext;
    private String url;
    private String thumbnail;

    public RedditPost(String title, String selftext, String url, String thumbnail) {
        this.title = title;
        this.selftext = selftext;
        this.url = url;
        this.thumbnail = thumbnail;
    }

    public String getTitle() {
        return title;
    }

    public String getSelftext() {
        return selftext;
    }

    public String getUrl() {
        return url;
    }

    public String getThumbnail() {
        return thumbnail;
    }
}
