package project3.wmariett.game;

import java.util.ArrayList;
import java.util.List;

public class Battle
{

    public static final String SUCCESS = "success";
    public static final String NOT_TURN = "not turn";
    public static final String NOT_ENOUGH_MANA = "not enough mana";

    public static final String BATTLE_OVER = "battle over";


    private Character player;
    private Character npc;

    private Character activePlayer;

    private ArrayList<String> log;

    private int turn;

    private boolean battleStarted;
    private boolean battleEnded;

    private Character winner;


    public Character getPlayer(){return player;}
    public Character getNpc(){return npc;}

    public Character getActivePlayer(){return activePlayer;}
    public Battle(Character player, Character npc)
    {
        this.player = player;
        this.npc = npc;
        this.battleStarted = false;
        this.battleEnded = false;

        this.turn = 0;
        this.log = new ArrayList<>();
        this.activePlayer = null;
        this.winner = null;

    }

    public void startBattle()
    {
        turn = 1;
        battleStarted = true;

        log.add("Battle Started");

        activePlayer = player.getStats().getSpeed() >= npc.getStats().getSpeed() ? player : npc;

        log.add(activePlayer.getCharacterName() + " goes first");
    }

    public String performAction(Character user, Useable action)
    {
        if(battleEnded)
            return BATTLE_OVER;

        if(!user.getCharacterName().equals(activePlayer.getCharacterName())) {
            return NOT_TURN;
        }

        if(user.getStats().getMana() < action.getCost())
            return NOT_ENOUGH_MANA;


        Character other = user.getCharacterName().equals(player.getCharacterName()) ? npc : player;

        action.Use(user, other);

        log.add(user.getCharacterName() + " used " + action.getName() + " on " + other.getCharacterName());

        if(other.getStats().isDead())
        {
            gameOver(user, other);
            return BATTLE_OVER;
        }

        nextTurn();

        return SUCCESS;

    }

    private void gameOver(Character winner, Character loser)
    {
        battleEnded = true;
        this.winner = winner;

        log.add(winner.getCharacterName() + " has defeated " + loser.getCharacterName());


    }

    private void nextTurn()
    {
        log.add("End of " + activePlayer.getCharacterName() + "'s turn");

        activePlayer = activePlayer.getCharacterName().equals(player.getCharacterName()) ? npc : player;
        turn++;

        log.add("Turn: " + turn);
        log.add(activePlayer.getCharacterName() + "'s turn");

    }


    public ArrayList<String> getLog() {
        return log;
    }

    public Character getWinner() {
        return winner;
    }

    public boolean IsOver() {
        return battleEnded;
    }
}
