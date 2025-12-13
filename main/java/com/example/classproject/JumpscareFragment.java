package com.example.classproject;

import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class JumpscareFragment extends Fragment {

    private MediaPlayer screech;

    public JumpscareFragment() {
        // Required empty public constructor
    }

    public static JumpscareFragment newInstance(String param1, String param2) {
        JumpscareFragment fragment = new JumpscareFragment();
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
        View view = inflater.inflate(R.layout.fragment_jumpscare, container, false);


        screech = MediaPlayer.create(getContext(), R.raw.screech);
        screech.start();


        new Handler().postDelayed(() ->
                ((MainActivity)getActivity())
                        .loadFragment(new StartMenuFragment()), 2000);


        return view;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (screech != null) {
            screech.release();
            screech = null;
        }
    }
}