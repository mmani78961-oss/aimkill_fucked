package com.sakib;

import android.content.Context;
import android.media.MediaPlayer;

public class SoundPlayer {
    private static MediaPlayer mediaPlayer;

    public static void playFinishGameSound(Context context) {
        try {
            // Release previous player if exists
            if (mediaPlayer != null) {
                mediaPlayer.release();
                mediaPlayer = null;
            }

            // Load from res/raw/finishgame.wav
            mediaPlayer = MediaPlayer.create(context, R.raw.finishgame);

            if (mediaPlayer == null) {
                throw new RuntimeException("MediaPlayer is NULL – check your raw file name!");
            }

            mediaPlayer.setLooping(false);
            mediaPlayer.start();

            // Release when finished
            mediaPlayer.setOnCompletionListener(mp -> {
                mp.release();
                mediaPlayer = null;
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void playSakib(Context context) {
        try {
            // Release previous player if exists
            if (mediaPlayer != null) {
                mediaPlayer.release();
                mediaPlayer = null;
            }

            // Load from res/raw/finishgame.wav
            mediaPlayer = MediaPlayer.create(context, R.raw.sakibcheats);

            if (mediaPlayer == null) {
                throw new RuntimeException("MediaPlayer is NULL – check your raw file name!");
            }

            mediaPlayer.setLooping(false);
            mediaPlayer.start();

            // Release when finished
            mediaPlayer.setOnCompletionListener(mp -> {
                mp.release();
                mediaPlayer = null;
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
