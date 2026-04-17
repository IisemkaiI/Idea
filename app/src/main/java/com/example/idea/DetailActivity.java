package com.example.idea;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.idea.data.AppDatabase;
import com.example.idea.data.Idea;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IDEA_ID = "idea_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        int ideaId = getIntent().getIntExtra(EXTRA_IDEA_ID, -1);

        if (ideaId == -1) {
            finish();
            return;
        }

        // Загружаем идею из БД в фоновом потоке
        new Thread(() -> {
            Idea idea = AppDatabase.getInstance(this).ideaDao().getIdeaById(ideaId);
            if (idea != null) {
                runOnUiThread(() -> showIdeaDetails(idea));
            }
        }).start();
    }

    private void showIdeaDetails(Idea idea) {
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvDifficulty = findViewById(R.id.tvDetailDifficulty);
        TextView tvFullDesc = findViewById(R.id.tvDetailFullDesc);
        TextView tvFeatures = findViewById(R.id.tvDetailFeatures);
        TextView tvDatabase = findViewById(R.id.tvDetailDatabase);
        TextView tvTech = findViewById(R.id.tvDetailTech);
        TextView tvTime = findViewById(R.id.tvDetailTime);

        tvTitle.setText(idea.title);
        tvDifficulty.setText("Сложность: " + idea.difficulty);
        tvFullDesc.setText(idea.fullDescription);
        tvFeatures.setText(parseFeatures(idea.features));
        tvDatabase.setText(idea.databaseSchema);
        tvTech.setText(parseTechnologies(idea.technologies));
        tvTime.setText("⏱ Время: " + idea.estimatedTime);
    }

    private String parseFeatures(String featuresJson) {
        if (featuresJson == null) return "";
        return featuresJson
                .replace("[", "")
                .replace("]", "")
                .replace("\"", "")
                .replace(",", "\n• ")
                .trim();
    }

    private String parseTechnologies(String techJson) {
        if (techJson == null) return "";
        return techJson
                .replace("[", "")
                .replace("]", "")
                .replace("\"", "")
                .replace(",", ", ");
    }
}