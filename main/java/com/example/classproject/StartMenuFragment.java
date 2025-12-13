package com.example.classproject;

import android.icu.text.SimpleDateFormat;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.Date;
import java.util.Locale;

public class StartMenuFragment extends Fragment {

    private TextView clockText;

    public StartMenuFragment() {
        // Required empty public constructor
    }

    public static StartMenuFragment newInstance(String param1, String param2) {
        StartMenuFragment fragment = new StartMenuFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_start_menu, container, false);


        clockText = view.findViewById(R.id.clockText);
        updateClock();


        view.findViewById(R.id.btnButtons).setOnClickListener(v ->
                ((MainActivity)getActivity()).loadFragment(new ButtonFragment()));


        view.findViewById(R.id.btnSettings).setOnClickListener(v ->
                ((MainActivity)getActivity()).loadFragment(new SettingsFragment()));


        return view;
    }

    private void updateClock() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                String time = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                        .format(new Date());
                clockText.setText(time);
                handler.postDelayed(this, 1000);
            }
        }, 0);
    }
}