package com.adityajain.semenretention;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PostsFragment extends Fragment {

    private ViewPager2 viewPager;
    private ProgressBar progressBar;

    public PostsFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_posts, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewPager = view.findViewById(R.id.viewPager);
        progressBar = view.findViewById(R.id.progressBar);

        fetchPosts();
    }

    private void fetchPosts() {
        if (!isAdded()) return;

        progressBar.setVisibility(View.VISIBLE);

        RedditApiService api = RetrofitClient.getClient().create(RedditApiService.class);
        api.getTopPosts().enqueue(new Callback<RedditResponse>() {
            @Override
            public void onResponse(@NonNull Call<RedditResponse> call,
                                   @NonNull Response<RedditResponse> response) {
                if (!isAdded()) return; // fragment detached

                progressBar.setVisibility(View.GONE);

                RedditResponse body = response.body();
                if (response.isSuccessful() && body != null && body.getData() != null) {
                    List<RedditChildren> children = body.getData().getChildren();

                    if (children == null || children.isEmpty()) {
                        Toast.makeText(getContext(), "No posts available", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    List<RedditResponse.RedditPost> posts = new ArrayList<>();
                    for (RedditResponse.RedditChildren child : children) {
                        if (child != null && child.getData() != null) {
                            posts.add(child.getData());
                        }
                    }

                    if (!posts.isEmpty()) {
                        PostSlideAdapter adapter = new PostSlideAdapter(posts); // ensure adapter signature uses RedditResponse.RedditPost
                        viewPager.setAdapter(adapter);
                    } else {
                        Toast.makeText(getContext(), "No posts available", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getContext(), "Invalid response from server", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<RedditResponse> call, @NonNull Throwable t) {
                if (!isAdded()) return;
                progressBar.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}


