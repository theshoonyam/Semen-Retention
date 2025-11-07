package com.adityajain.semenretention;

public class RedditResponse {
    private String kind;
    private RedditData data;

    public RedditData getData() { return data; }

    public static class RedditData {
        private List<RedditChildren> children;
        public List<RedditChildren> getChildren() { return children; }
    }

    public static class RedditChildren {
        private RedditPost data;
        public RedditPost getData() { return data; }
    }

    public static class RedditPost {
        private String title;
        private String selftext;
        public String getTitle() { return title; }
        public String getSelftext() { return selftext; }
    }
}
