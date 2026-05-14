package com.canonnew.Map;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.canonnew.R;

public class ImageViewActivity extends AppCompatActivity {
    ImageView imageView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_view);
        imageView=findViewById(R.id.image_id);
        Intent intent = getIntent();
        String image_path= intent.getStringExtra("Image");
        // Uri fileUri = Uri.parse(image_path);
        Glide.with(getApplicationContext()).load(image_path).into(imageView);
    }
}