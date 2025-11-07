package com.adityajain.semenretention;

import retrofit2.Call;
import retrofit2.http.GET;

public interface RedditApiService {
    @GET("/r/semenretention/top.json?limit=10")
    Call<RedditResponse> getTopPosts();
}
