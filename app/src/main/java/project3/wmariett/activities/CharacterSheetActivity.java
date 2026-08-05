package project3.wmariett.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import project3.wmariett.R;
import project3.wmariett.game.Character;
import project3.wmariett.util.DataManager;

public class CharacterSheetActivity extends AppCompatActivity {

    String characterName;
    Character player;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_character_sheet);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent data = getIntent();
        characterName = data.getStringExtra("characterName");

        player = DataManager.loadPlayerCharacter(this, DataManager.filePathFromName(characterName));

        Button doneButton = findViewById(R.id.CharacterSheetDoneButton);
        doneButton.setOnClickListener(v -> {
            Intent intent = new Intent(CharacterSheetActivity.this, GameActivity.class);
            intent.putExtra("characterName", characterName);
            startActivity(intent);
            finish();

        });


        TextView characterNameLabel = findViewById(R.id.CharacterSheetName);
        characterNameLabel.setText(characterName);

        ImageView characterPicture = findViewById(R.id.CharacterSheetImage);
        int resId = getResources().getIdentifier(player.getSpriteName(), "drawable", getPackageName());
        characterPicture.setImageResource(resId);

        TextView characterLevel = findViewById(R.id.CharacterSheetLevel);
        characterLevel.setText("Level: " + player.getStats().getLevel());

        TextView characterExp = findViewById(R.id.CharacterSheetExp);
        characterExp.setText("Exp: " + player.getStats().getCurrentExp() + "/" + player.getStats().getMaxExp());

        TextView characterHealth = findViewById(R.id.CharacterSheetHealth);
        characterHealth.setText("Health: " + player.getStats().getHealth() + "/" + player.getStats().getMaxHealth());

        TextView characterMana = findViewById(R.id.CharacterSheetMana);
        characterMana.setText("Mana: " + player.getStats().getMana() + "/" + player.getStats().getMaxMana());

        TextView characterStrength = findViewById(R.id.CharacterSheetStrength);
        characterStrength.setText("Strength: " + player.getStats().getStrength());

        TextView characterAgility = findViewById(R.id.CharacterSheetAgility);
        characterAgility.setText("Agility: " + player.getStats().getAgility());

        TextView characterIntelligence = findViewById(R.id.CharacterSheetIntelligence);
        characterIntelligence.setText("Intelligence: " + player.getStats().getIntelligence());

        TextView characterGold = findViewById(R.id.CharacterSheetGold);
        characterGold.setText("Gold: " + player.getGold());

    }
}