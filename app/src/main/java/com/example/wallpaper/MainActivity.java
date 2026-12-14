package com.example.wallpaper;   // keep YOUR project's package line

import android.app.WallpaperManager;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.IOException;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // pictures stored in res/drawable
    int[] images = {R.drawable.wall1, R.drawable.wall2, R.drawable.wall3, R.drawable.wall4};
    int last = -1;   // previous picture
    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnChange).setOnClickListener(v -> changeWallpaper());
    }

    void changeWallpaper() {
        int index;
        do {
            index = random.nextInt(images.length);
        } while (index == last);   // don't repeat the same picture
        last = index;

        try {
            WallpaperManager.getInstance(this).setResource(images[index]);
            Toast.makeText(this, "Wallpaper changed", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Failed to change wallpaper", Toast.LENGTH_SHORT).show();
        }
    }
}