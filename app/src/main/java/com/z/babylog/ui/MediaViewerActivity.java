package com.z.babylog.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.z.babylog.R;

public class MediaViewerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_media_viewer);

        ImageView imageView = findViewById(R.id.imageView);

        VideoView videoView = findViewById(R.id.videoView);

        String path = getIntent().getStringExtra("path");

        int type = getIntent().getIntExtra("type",0);


        if(type == 1){

            imageView.setVisibility(View.VISIBLE);

            Glide.with(this)
                    .load(path)
                    .into(imageView);

        }
        else if(type == 2){

            videoView.setVisibility(View.VISIBLE);

            videoView.setVideoPath(path);

            videoView.start();

        }

    }
}