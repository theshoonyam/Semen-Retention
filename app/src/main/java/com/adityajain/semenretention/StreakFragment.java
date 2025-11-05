package com.adityajain.semenretention;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

public class StreakFragment extends Fragment {

    public StreakFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Replace with your actual streak layout and logic
        return inflater.inflate(R.layout.fragment_streak, container, false);
    }
}
