package project3.wmariett.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import project3.wmariett.R;
import project3.wmariett.game.Character;
import project3.wmariett.util.DataManager;

public class LevelUpActivity extends AppCompatActivity {

    String characterName;
    Character player;

    TextView characterStrength;
    TextView characterAgility;
    TextView characterIntelligence;

    TextView pointsText;

    Button incStr;
    Button decStr;

    Button incAgi;
    Button decAgi;

    Button incInt;
    Button decInt;

    private int pointsRemaining = 10;

    private int startingStrength;
    private int currentStrength;


    private int startingAgility;
    private int currentAgility;

    private int startingIntelligence;
    private int currentIntelligence;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_level_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent data = getIntent();
        characterName = data.getStringExtra("characterName");

        player = DataManager.loadPlayerCharacter(this, DataManager.filePathFromName(characterName));

        Button doneButton = findViewById(R.id.LevelUpDoneButton);
        doneButton.setOnClickListener(v -> {

            if(pointsRemaining > 0)
            {
                Toast.makeText(getBaseContext(), "Not all points are spent.", Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle("Confirm Level Up")
                    .setMessage("Are you sure you want to confirm level up?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        saveNewStats();

                        Intent intent = new Intent(LevelUpActivity.this, GameActivity.class);
                        intent.putExtra("characterName", characterName);
                        startActivity(intent);
                        finish();

                    })
                    .setNegativeButton("No", null)
                    .show();

        });


        ImageView characterPicture = findViewById(R.id.LevelUpImage);
        int resId = getResources().getIdentifier(player.getSpriteName(), "drawable", getPackageName());
        characterPicture.setImageResource(resId);

        TextView characterLevel = findViewById(R.id.LevelUpLevel);
        characterLevel.setText(player.getStats().getLevel() + " -> " + (player.getStats().getLevel()+1));


        pointsText = findViewById(R.id.LevelUpPoints);
        pointsText.setText("Points Remaining: " + pointsRemaining);


        characterStrength = findViewById(R.id.LevelUpStrength);
        characterAgility = findViewById(R.id.LevelUpAgility);
        characterIntelligence = findViewById(R.id.LevelUpIntelligence);

        incStr = findViewById(R.id.LevelUpStrengthInc);
        decStr = findViewById(R.id.LevelUpStrengthDec);

        incAgi = findViewById(R.id.LevelUpAgilityInc);
        decAgi = findViewById(R.id.LevelUpAgilityDec);

        incInt = findViewById(R.id.LevelUpIntelligenceInc);
        decInt = findViewById(R.id.LevelUpIntelligenceDec);

        startingStrength = player.getStats().getStrength();
        currentStrength = startingStrength;

        startingAgility = player.getStats().getAgility();
        currentAgility = startingAgility;

        startingIntelligence = player.getStats().getIntelligence();
        currentIntelligence = startingIntelligence;


        updateFields();
        initListeners();

    }

    private void initListeners()
    {
        incStr.setOnClickListener(v -> {
            if(pointsRemaining <= 0)
                return;

            pointsRemaining--;
            currentStrength++;

            updateFields();
            updatePoints();
        });

        decStr.setOnClickListener(v -> {
            if(currentStrength <= startingStrength)
                return;

            pointsRemaining++;
            currentStrength--;

            updateFields();
            updatePoints();
        });


        incAgi.setOnClickListener(v -> {
            if(pointsRemaining <= 0)
                return;

            pointsRemaining--;
            currentAgility++;

            updateFields();
            updatePoints();
        });

        decAgi.setOnClickListener(v -> {
            if(currentAgility <= startingAgility)
                return;

            pointsRemaining++;
            currentAgility--;

            updateFields();
            updatePoints();
        });


        incInt.setOnClickListener(v -> {
            if(pointsRemaining <= 0)
                return;

            pointsRemaining--;
            currentIntelligence++;

            updateFields();
            updatePoints();
        });

        decInt.setOnClickListener(v -> {
            if(currentIntelligence <= startingIntelligence)
                return;

            pointsRemaining++;
            currentIntelligence--;

            updateFields();
            updatePoints();
        });

    }

    private void updatePoints()
    {
        pointsText.setText("Points Remaining: " + pointsRemaining);
    }

    private void updateFields() {
        characterStrength.setText("Strength: " + currentStrength);
        characterAgility.setText("Agility: " + currentAgility);
        characterIntelligence.setText("Intelligence: " + currentIntelligence);
    }

    private void saveNewStats()
    {
        int newExp = player.getStats().getCurrentExp() - player.getStats().getMaxExp();
        int newLevel = player.getStats().getLevel() + 1;

        int newMaxExp = newLevel * 100;

        player.getStats().setCurrentExp(newExp);
        player.getStats().setMaxExp(newMaxExp);
        player.getStats().setLevel(newLevel);

        player.getStats().setStrength(newLevel);


        player.getStats().setStrength(currentStrength);
        player.getStats().setAgility(currentAgility);
        player.getStats().setIntelligence(currentIntelligence);

        player.getStats().updateStats();


        DataManager.savePlayerCharacter(this, player, DataManager.filePathFromName(characterName));

    }
}