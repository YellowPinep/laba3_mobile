package com.example.laba3;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class FrameViewerActivity extends AppCompatActivity {
    private ImageView imageView;
    private ImageButton btnChange;
    private int[] images = {
            R.drawable.image_1,
            R.drawable.image_2,
            R.drawable.image_3
    };
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frame_viewer);

        imageView = findViewById(R.id.image_view);
        btnChange = findViewById(R.id.btn_change);

        btnChange.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % images.length;
            imageView.setImageResource(images[currentIndex]);
        });
    }
}