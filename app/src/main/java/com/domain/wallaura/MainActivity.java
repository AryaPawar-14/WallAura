package com.domain.wallaura;

import android.app.WallpaperManager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.util.Log;




public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    private final ExecutorService executorService = Executors.newCachedThreadPool(); // Use cached thread pool for better performance

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setWallpaper(R.id.setButton1, R.drawable.wall1);
        setWallpaper(R.id.setButton2, R.drawable.wall2);
        setWallpaper(R.id.setButton3, R.drawable.wall3);
        setWallpaper(R.id.setButton4, R.drawable.wall4);
        setWallpaper(R.id.setButton5, R.drawable.wall5);
        setWallpaper(R.id.setButton6, R.drawable.wall6);
        setWallpaper(R.id.setButton7, R.drawable.wall7);
        setWallpaper(R.id.setButton8, R.drawable.wall8);
        setWallpaper(R.id.setButton9, R.drawable.wall9);
        setWallpaper(R.id.setButton10, R.drawable.wall10);
        setWallpaper(R.id.setButton11, R.drawable.wall11);
    }

    private void setWallpaper(int buttonId, int imageId) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v ->
            executorService.execute(() -> {
                try {
                    WallpaperManager wallpaperManager = WallpaperManager.getInstance(getApplicationContext());

                    InputStream inputStream = getResources().openRawResource(imageId);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] buffer = new byte[1024];
                    int bytesRead;
                    while ((bytesRead = inputStream.read(buffer)) != -1) {
                        byteArrayOutputStream.write(buffer, 0, bytesRead);
                    }
                    inputStream.close();

                    wallpaperManager.setStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));

                    runOnUiThread(() ->
                            Toast.makeText(MainActivity.this, "Wallpaper set successfully!", Toast.LENGTH_SHORT).show()
                    );

                } catch (IOException e) {
                    Log.e(TAG, "Failed to set wallpaper", e);
                    runOnUiThread(() ->
                            Toast.makeText(MainActivity.this, "Failed to set wallpaper", Toast.LENGTH_SHORT).show()
                    );
                }
            });

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }
}

