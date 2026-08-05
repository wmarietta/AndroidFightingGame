package project3.wmariett.game;

import java.util.ArrayList;

public class Character
{

    private String spriteName;
    private String characterName;

    private Stats stats;
    private ArrayList<Ability> abilities;
    private ArrayList<Item> items;


    private int gold;

    public Character()
    {
        this.spriteName = "goku";
        this.characterName = "Default Character";
        this.stats = new Stats();
        this.abilities = new ArrayList<Ability>();
        this.items = new ArrayList<Item>();
        this.gold = 0;
    }

    public Character(String characterName, Stats stats, ArrayList<Ability> abilities, ArrayList<Item> items, String spriteName, int gold)
    {
        this.spriteName = spriteName;
        this.characterName = characterName;
        this.stats = stats;
        this.abilities = abilities;
        this.items = items;
        this.gold = gold;
    }

    public Character(String characterName, String spriteName, ArrayList<Ability>abilities, ArrayList<Item> items)
    {
        this.characterName = characterName;
        this.spriteName = spriteName;
        this.abilities = abilities;
        this.items = items;
        this.gold = 0;
        this.stats = new Stats();
    }



    public int applyEffect(String affectedStat, int magnitutde)
    {
        int result = magnitutde;

        if(affectedStat.equals(Stats.HEALTH))
        {
            stats.modifyHealth(magnitutde);
        }

        else if(affectedStat.equals(Stats.MAX_HEALTH))
        {
            stats.modifyMaxHealth(magnitutde);
        }

        else if(affectedStat.equals(Stats.MANA))
        {
            stats.modifyMana(magnitutde);
        }

        else if(affectedStat.equals(Stats.MAX_MANA))
        {
            stats.modifyMaxMana(magnitutde);
        }


        return result;
    }

    public String getSpriteName() {
        return spriteName;
    }

    public void setSpriteName(String spriteName) {
        this.spriteName = spriteName;
    }

    public String getCharacterName() {
        return characterName;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    public Stats getStats() {
        return stats;
    }

    public void setStats(Stats stats) {
        this.stats = stats;
    }

    public ArrayList<Ability> getAbilities() {
        return abilities;
    }

    public void setAbilities(ArrayList<Ability> abilities) {
        this.abilities = abilities;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public void setItems(ArrayList<Item> items) {
        this.items = items;
    }

    public int getGold() {
        return gold;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }
}
