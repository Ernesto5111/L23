package com.example.l23;

import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.VideoView;

public class MainActivity extends AppCompatActivity {

    private Button btnPlaySound;
    private VideoView videoView;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPlaySound = findViewById(R.id.btnPlaySound);
        videoView = findViewById(R.id.videoView);

        // --- Obsługa Dźwięku ---
        btnPlaySound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Zapobiegaj odtwarzaniu wielu dźwięków naraz
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }
                // Tworzenie i start odtwarzacza
                mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.sound_effect);
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                }
            }
        });

        // --- Obsługa Wideo ---
        // 1. Zbudowanie ścieżki URI do zasobu
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.sample_video;
        Uri uri = Uri.parse(videoPath);

        // 2. Ustawienie URI w VideoView
        videoView.setVideoURI(uri);

        // 3. Dodanie standardowych kontrolek (play, pause, pasek postępu)
        MediaController mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Bardzo ważne! Zwolnij zasoby, gdy aktywność jest niszczona.
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}