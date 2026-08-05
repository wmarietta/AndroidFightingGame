package project3.wmariett.game;

import android.util.Log;

public class Ability implements Useable {

    public static final String TARGET_SELF = "self";
    public static final String TARGET_OTHER = "other";

    public static final String ABILITY_TYPE_PHYSICAL = "physical";
    public static final String ABILITY_TYPE_SPECIAL = "special";
    public static final String ABILITY_TYPE_NONE = "none";



    private String name;
    private String description;

    private int cost;

    private String target;

    private String spriteName;

    private String affectedStat;

    private int magnitude;

    private String abilityType;


    public Ability()
    {
        this.name = "Default Ability";
        this.description = "Default Description";
        this.target = TARGET_OTHER;
        this.spriteName = "goku";
        this.affectedStat = Stats.HEALTH;
        this.magnitude = 10;
        this.abilityType = ABILITY_TYPE_PHYSICAL;
        this.cost = 0;

    }

    public Ability(String name, String description, String target, String spriteName, String affectedStat, int magnitude, String abilityType, int cost)
    {
        this.name = name;
        this.description = description;
        this.target = target.equals(TARGET_SELF) ? TARGET_SELF : TARGET_OTHER;
        //this.target = target;
        this.spriteName = spriteName;
        this.affectedStat = affectedStat;
        this.magnitude = magnitude;
        this.abilityType = abilityType;
        this.cost = cost;
    }

    @Override
    public void Use(Character user, Character other)
    {

        Log.w(this.name + " Used", "User: " + user.getCharacterName() + " Other: " + other.getCharacterName());

        Character targetChar = this.target.equals(TARGET_SELF) ? user : other;
        Log.w(this.name + " Used", "Target: " + targetChar.getCharacterName());
        int result = targetChar.applyEffect(this.affectedStat, magnitude);

        int newManaTotal = user.getStats().getMana() - this.cost;
        user.getStats().setMana(newManaTotal);
    }

    public String getAbilityType() {
        return abilityType;
    }

    public void setAbilityType(String abilityType) {
        this.abilityType = abilityType;
    }

    public String getSpriteName() {
        return spriteName;
    }

    public void setSpriteName(String spriteName) {
        this.spriteName = spriteName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCost() {
        return cost;
    }

    @Override
    public String getUseType() {
        return abilityType;
    }

    @Override
    public String getTargetType() {
        return target;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }
}


