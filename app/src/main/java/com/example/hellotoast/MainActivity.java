package com.example.hellotoast;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private int count = 0;
    private TextView textCount;

    private static final String[] MOTIVATIONS = {
        "You got this. Keep pushing.",
        "Small steps still move you forward.",
        "Every win counts. Log it.",
        "Discipline beats motivation every time.",
        "Today's effort is tomorrow's result.",
        "Progress, not perfection.",
        "One more win won't hurt."
    };

    private int motivationIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textCount = findViewById(R.id.text_count);
        Button buttonMotivate = findViewById(R.id.button_motivate);
        Button buttonWin = findViewById(R.id.button_win);
        Button buttonReset = findViewById(R.id.button_reset);

        buttonMotivate.setOnClickListener(v -> {
            Toast.makeText(this, MOTIVATIONS[motivationIndex % MOTIVATIONS.length], Toast.LENGTH_LONG).show();
            motivationIndex++;
        });

        buttonWin.setOnClickListener(v -> {
            count++;
            textCount.setText(String.valueOf(count));
            if (count == 5) {
                Toast.makeText(this, "5 wins! You're building momentum.", Toast.LENGTH_SHORT).show();
            } else if (count == 10) {
                Toast.makeText(this, "10 wins. That's a streak!", Toast.LENGTH_SHORT).show();
            } else if (count == 25) {
                Toast.makeText(this, "25?! You're seriously crushing it.", Toast.LENGTH_LONG).show();
            }
        });

        buttonReset.setOnClickListener(v -> {
            count = 0;
            textCount.setText("0");
            Toast.makeText(this, "Fresh start. Let's go.", Toast.LENGTH_SHORT).show();
        });
    }
}
