package com.example.classproject;

import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;

import java.util.Random;


public class ButtonFragment extends Fragment {

    private int pressCount = 0;
    private MediaPlayer player;

    public ButtonFragment() {
        // Required empty public constructor
    }
    public static ButtonFragment newInstance(String param1, String param2) {
        ButtonFragment fragment = new ButtonFragment();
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
        View view = inflater.inflate(R.layout.fragment_button, container, false);
        FrameLayout layout = view.findViewById(R.id.buttonContainer);


        player = MediaPlayer.create(getContext(), R.raw.button_sound);


        Random random = new Random();

        DisplayMetrics dm = getResources().getDisplayMetrics();
        int screenWidth = dm.widthPixels;
        int screenHeight = dm.heightPixels;

        for (int i = 0; i < 40; i++) {
            Button b = new Button(getContext());
            b.setText(getString(R.string.button_label));
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.WRAP_CONTENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT
            );


            int maxX = screenWidth - 300;
            int maxY = screenHeight - 300;


            params.leftMargin = random.nextInt(Math.max(maxX, 1));
            params.topMargin = random.nextInt(Math.max(maxY, 1));


            b.setLayoutParams(params);
            b.setOnClickListener(v -> onButtonPressed());
            layout.addView(b);
        }
        return view;
    }

    private void onButtonPressed() {
        pressCount++;


        MediaPlayer mp = MediaPlayer.create(getContext(), R.raw.button_sound);
        mp.setOnCompletionListener(MediaPlayer::release);
        mp.start();


        if (pressCount >= 25) {
            ((MainActivity)getActivity())
                    .loadFragment(new JumpscareFragment());
        }
    }
}