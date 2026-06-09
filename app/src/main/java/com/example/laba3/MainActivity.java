package com.example.laba3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnChat = findViewById(R.id.btn_chat);
        Button btnViewer = findViewById(R.id.btn_viewer);

        btnChat.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ChatConstraintActivity.class));
        });

        btnViewer.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, FrameViewerActivity.class));
        });
    }
}