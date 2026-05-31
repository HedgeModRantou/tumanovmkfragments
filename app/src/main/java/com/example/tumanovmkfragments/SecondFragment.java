package com.example.tumanovmkfragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class SecondFragment extends Fragment {

    private int counter = 0;
    private TextView tvCounter;

    public SecondFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            counter = savedInstanceState.getInt("counter", 0);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_second, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvCounter = view.findViewById(R.id.tvCounter);
        tvCounter.setText(String.valueOf(counter));

        view.findViewById(R.id.btnPlus).setOnClickListener(v -> {
            counter++;
            tvCounter.setText(String.valueOf(counter));
        });

        view.findViewById(R.id.btnMinus).setOnClickListener(v -> {
            counter--;
            tvCounter.setText(String.valueOf(counter));
        });

        view.findViewById(R.id.btnReset).setOnClickListener(v -> {
            counter = 0;
            tvCounter.setText(String.valueOf(counter));
        });

        view.findViewById(R.id.btnGoToFrag1).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).showFragment(1);
            }
        });

        view.findViewById(R.id.btnGoToFrag3).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).showFragment(3);
            }
        });
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("counter", counter);
    }
}
