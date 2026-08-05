package project3.wmariett.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import project3.wmariett.R;
import project3.wmariett.util.DataManager;
import project3.wmariett.game.Character;


public class GameActivity extends AppCompatActivity {

    Character player;

    String characterName;

    Button battleButton;
    Button shopButton;
    Button characterSheetButton;
    Button characterSelectButton;

    Button levelUpButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent data = getIntent();
        characterName = data.getStringExtra("characterName");


        player = DataManager.loadPlayerCharacter(this, DataManager.filePathFromName(characterName));



        battleButton = findViewById(R.id.GameBattleButton);
        shopButton = findViewById(R.id.GameShopButton);
        characterSheetButton = findViewById(R.id.GameCharacterSheetButton);
        characterSelectButton = findViewById(R.id.GameCharacterSelectButton);
        levelUpButton = findViewById(R.id.GameLevelUpButton);

        if(player.getStats().getCurrentExp() < player.getStats().getMaxExp())
            levelUpButton.setVisibility(View.INVISIBLE);

        battleButton.setOnClickListener(v -> {
            Intent intent = new Intent(GameActivity.this, BattleActivity.class);
            intent.putExtra("characterName", characterName);
            startActivity(intent);
        });

        shopButton.setOnClickListener(v -> {
            Intent intent = new Intent(GameActivity.this, ShopActivity.class);
            intent.putExtra("characterName", characterName);
            startActivity(intent);
        });

        characterSheetButton.setOnClickListener(v -> {
            Intent intent = new Intent(GameActivity.this, CharacterSheetActivity.class);
            intent.putExtra("characterName", characterName);
            startActivity(intent);
        });

        levelUpButton.setOnClickListener( v-> {
            Intent intent = new Intent(GameActivity.this, LevelUpActivity.class);
            intent.putExtra("characterName", characterName);
            startActivity(intent);
        });

        characterSelectButton.setOnClickListener(v -> {
            Intent intent = new Intent(GameActivity.this, CharacterSelectActivity.class);
            startActivity(intent);
            finish();
        });



    }

    @Override
    protected void onResume() {
        super.onResume();

        player = DataManager.loadPlayerCharacter(this, DataManager.filePathFromName(characterName));
        if(player.getStats().getCurrentExp() < player.getStats().getMaxExp())
            levelUpButton.setVisibility(View.INVISIBLE);
        else
            levelUpButton.setVisibility(View.VISIBLE);
    }
}