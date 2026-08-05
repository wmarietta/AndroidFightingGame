package project3.wmariett.activities;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Point;
import android.os.Bundle;
import android.util.Log;
import android.view.WindowMetrics;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import java.sql.Time;
import java.util.Random;

import project3.wmariett.R;
import project3.wmariett.fragments.battle.BattleGraphicsFragment;
import project3.wmariett.fragments.battle.BattleUIFragment;
import project3.wmariett.game.Ability;
import project3.wmariett.game.Battle;
import project3.wmariett.game.Character;
import project3.wmariett.game.Useable;
import project3.wmariett.util.DataManager;

public class BattleActivity extends AppCompatActivity {


    BattleGraphicsFragment battleGraphics;
    BattleUIFragment battleUI;

    Ability flee;

    Character player;
    Character npc;

    Battle battle;

    public Battle getBattle(){return battle;}

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_battle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        Intent data = getIntent();
        String characterName = data.getStringExtra("characterName");
        player = DataManager.loadPlayerCharacter(this, DataManager.filePathFromName(characterName));
        npc = DataManager.loadNPC(this, DataManager.filePathFromName("Vegeta"));

        battleGraphics = (BattleGraphicsFragment) getSupportFragmentManager().findFragmentById(R.id.fragmentBattleGraphics);
        battleUI = (BattleUIFragment) getSupportFragmentManager().findFragmentById(R.id.fragmentBattleUI);

        battle = new Battle(player, npc);

        battleUI.setCharacters(player, npc);

        flee = DataManager.loadAbility(this, DataManager.filePathFromName("Flee"));


        WindowMetrics windowMetrics = battleGraphics.requireActivity().getWindowManager().getCurrentWindowMetrics();
        battleGraphics.initScreenSize(windowMetrics.getBounds().width(), (int)(windowMetrics.getBounds().height()/2.2));
        battleGraphics.initCharacters(player, npc);


    }

    public void beginBattle()
    {
        battle.startBattle();
        if(battle.getActivePlayer().equals(npc))
        {
            NPCTurn();
        }
    }

    public void NPCTurn()
    {

        battleUI.updateUI();


        //a very awkward way to make the npc take its turn 1sec after the player
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }



        boolean validMove = false;
        Random randomGenerator = new Random();
        while(!validMove) {

            int randomIndex = randomGenerator.nextInt(npc.getAbilities().size());
            Ability ability = npc.getAbilities().get(randomIndex);
            String result = NPCPerformAction(npc, ability);
            validMove = result.equals(Battle.SUCCESS) || result.equals(Battle.BATTLE_OVER);
        }



        if(battle.IsOver())
        {
            endBattle();
        }

        battleUI.updateUI();
    }

    public String PerformAction(Character user, Useable useable)
    {
        //Log.w("Battle:", user.getCharacterName() + " used " + useable.getName());
        if(useable.getName().equals(flee.getName()))
        {
            fleeBattle();
            return Battle.BATTLE_OVER;
        }

        //battleGraphics.characterAction(user, useable);

        String result = battle.performAction(user, useable);
        //Log.w("Battle Log", battle.getLog().toString());

        if(result.equals(Battle.SUCCESS))
            battleGraphics.characterAction(user, useable);


        return result;
    }

    public String NPCPerformAction(Character user, Useable useable)
    {
        if(useable.getName().equals(flee.getName()))
        {
            fleeBattle();
            return Battle.BATTLE_OVER;
        }

        String result = battle.performAction(user, useable);

        if(result.equals(Battle.SUCCESS))
            battleGraphics.characterAction(user, useable);

        return result;
    }

    private void fleeBattle()
    {
        Intent intent = new Intent(BattleActivity.this, GameActivity.class);
        intent.putExtra("characterName", player.getCharacterName());
        startActivity(intent);
        finish();
    }

    public void endBattle()
    {

        Log.w("Battle Log", battle.getLog().toString());

        if(battle.getWinner() == null)
        {
            Intent intent = new Intent(BattleActivity.this, GameActivity.class);
            intent.putExtra("characterName", player.getCharacterName());
            startActivity(intent);
            finish();
            return;
        }

        if(battle.getWinner().equals(player)) {


            int newExpTotal = player.getStats().getCurrentExp() + npc.getStats().getCurrentExp();
            player.getStats().setCurrentExp(newExpTotal);

            int newGoldTotal = player.getGold() + npc.getGold();
            player.setGold(newGoldTotal);

            player.getStats().setHealth(player.getStats().getMaxHealth());
            player.getStats().setMana(player.getStats().getMaxMana());

            new AlertDialog.Builder(this)
                    .setTitle("Victory!")
                    .setMessage("You have defeated " + npc.getCharacterName() + "!")
                    .setPositiveButton("Done", (dialog, which) -> {

                        //player.setItems(battle.getWinner().getItems());
                        DataManager.savePlayerCharacter(this, player, DataManager.filePathFromName(player.getCharacterName()));

                        Intent intent = new Intent(BattleActivity.this, GameActivity.class);
                        intent.putExtra("characterName", player.getCharacterName());
                        startActivity(intent);
                        finish();

                    })
                    .show();
        }

        else
        {
            new AlertDialog.Builder(this)
                    .setTitle("Defeat")
                    .setMessage("You were defeated by " + npc.getCharacterName())
                    .setPositiveButton("Done", (dialog, which) -> {

                        Intent intent = new Intent(BattleActivity.this, GameActivity.class);
                        intent.putExtra("characterName", player.getCharacterName());
                        startActivity(intent);
                        finish();

                    })
                    .show();
        }

    }
}