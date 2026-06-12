package com.example.gymmate;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WorkoutDetailActivity extends AppCompatActivity {

    private TextView tvWorkoutTitle, tvRepsValue, tvDifficultyValue;
    private SeekBar seekBarReps;
    private RadioGroup radioGroupDifficulty;
    private CheckBox cbFavorite;
    private Button btnSaveProgress, btnShare, btnOpenTutorial;
    private DatabaseHelper dbHelper;
    private String workoutName;
    private int selectedReps = 0;
    private String selectedDifficulty = "Beginner";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_detail);

        //Find views
        tvWorkoutTitle = findViewById(R.id.tvWorkoutTitle);
        tvRepsValue = findViewById(R.id.tvRepsValue);
        seekBarReps = findViewById(R.id.seekBarReps);
        radioGroupDifficulty = findViewById(R.id.radioGroupDifficulty);
        tvDifficultyValue = findViewById(R.id.tvDifficultyValue);
        cbFavorite = findViewById(R.id.cbFavorite);
        btnSaveProgress = findViewById(R.id.btnSaveProgress);
        btnShare = findViewById(R.id.btnShare);
        btnOpenTutorial = findViewById(R.id.btnOpenTutorial);

        //Initialize DatabaseHelper
        dbHelper = new DatabaseHelper(this);

        //Get workout name from Intent
        workoutName = getIntent().getStringExtra("WORKOUT_NAME");
        tvWorkoutTitle.setText(workoutName);

        //SeekBar listener for reps
        seekBarReps.setMax(50);
        seekBarReps.setProgress(0);
        tvRepsValue.setText("Reps: 0");
        seekBarReps.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                selectedReps = progress;
                tvRepsValue.setText("Reps: " + progress);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) { }
            @Override public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        //RadioGroup listener for difficulty (replace switch with if/else)
        radioGroupDifficulty.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioBeginner) {
                selectedDifficulty = "Beginner";
            }
            else if (checkedId == R.id.radioIntermediate) {
                selectedDifficulty = "Intermediate";
            }
            else if (checkedId == R.id.radioAdvanced) {
                selectedDifficulty = "Advanced";
            }
            tvDifficultyValue.setText("Difficulty: " + selectedDifficulty);
        });

        //Save progress button
        btnSaveProgress.setOnClickListener(v -> {
            if (selectedReps == 0) {
                Toast.makeText(this, "Set reps first.", Toast.LENGTH_SHORT).show();
                return;
            }

            //Get current date as String
            String currentDate = new SimpleDateFormat("yyyy-MM-dd",
                    Locale.getDefault()).format(new Date());

            //Save to SQLite (only using reps and workout name; difficulty & favorite can be extended)
            long id = dbHelper.insertProgress(currentDate, workoutName, selectedReps);
            if (id > 0) {
                Toast.makeText(this, "Progress saved.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error saving progress.", Toast.LENGTH_SHORT).show();
            }
        });

        //Share workout (implicit intent)
        btnShare.setOnClickListener(v -> {
            String shareText = "I just did " + selectedReps +
                    " reps of " + workoutName + " (" + selectedDifficulty + ")!";

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });

        //Open YouTube tutorial (implicit intent)
        btnOpenTutorial.setOnClickListener(v -> {
            // For simplicity, we’ll search YouTube for "<workoutName> exercise"
            String query = workoutName.replace(" ", "+") + "+exercise";
            Uri youtubeSearch = Uri.parse(
                    "https://www.youtube.com/results?search_query=" + query);
            Intent ytIntent = new Intent(Intent.ACTION_VIEW, youtubeSearch);
            startActivity(ytIntent);
        });
    }
}

