package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class FeedbackActivity extends AppCompatActivity {
    private int starsCount = 3;
    private ImageView[] starViews = new ImageView[5];
    private TextInputEditText etComment;
    private MaterialButton btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.feedback);

        starViews[0] = findViewById(R.id.star1);
        starViews[1] = findViewById(R.id.star2);
        starViews[2] = findViewById(R.id.star3);
        starViews[3] = findViewById(R.id.star4);
        starViews[4] = findViewById(R.id.star5);
        etComment = findViewById(R.id.etComment);
        btnSubmit = findViewById(R.id.btnSubmit);

        for (int i = 0; i < starViews.length; i++) {
            final int index = i;
            starViews[i].setOnClickListener(v -> {
                starsCount = index + 1;
                updateStars();
            });
        }

        btnSubmit.setOnClickListener(v -> {
            String comment = etComment.getText().toString().trim();
            if (comment.isEmpty()) {
                Toast.makeText(this, "Добавьте комментарий", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, "Отзыв опубликован! Рейтинг: " + starsCount, Toast.LENGTH_SHORT).show();
            finish();
        });

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalAccountActivity.class)));
    }

    private void updateStars() {
        for (int i = 0; i < starViews.length; i++) {
            if (i < starsCount) {
                starViews[i].setImageResource(R.drawable.star_filled);
            } else {
                starViews[i].setImageResource(R.drawable.star_outline);
            }
        }
    }
}