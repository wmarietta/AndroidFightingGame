package project3.wmariett.game;

public class Stats
{
    public static final String HEALTH = "health";
    public static final String MAX_HEALTH = "max_health";
    public static final String MANA = "mana";
    public static final String MAX_MANA = "max_mana";

    public static final String STRENGTH = "strength";
    public static final String INTELLIGENCE = "intelligence";
    public static final String AGILITY = "agility";




    private int health;
    private int maxHealth;

    private int mana;
    private int maxMana;

    private int strength;
    private int intelligence;
    private int agility;


    private int level;
    private int currentExp;
    private int maxExp;

    public Stats()
    {
        this.level = 1;
        this.currentExp = 0;
        this.maxExp = 100;

        health = 100;
        maxHealth = 100;

        mana = 100;
        maxMana = 100;

        strength = 10;
        intelligence = 10;
        agility = 10;
    }

    public Stats(int level, int exp, int maxExp, int health, int maxHealth, int mana, int maxMana, int strength, int intelligence, int agility)
    {

        this.level = level;
        this.currentExp = exp;
        this.maxExp = maxExp;

        this.health = health;
        this.maxHealth = maxHealth;
        this.mana = mana;
        this.maxMana = maxMana;
        this.strength = strength;
        this.intelligence = intelligence;
        this.agility = agility;
    }


    public int getSpeed()
    {
        return 5 + (agility / 4);
    }

    public double getCritChance()
    {

        return 5 + agility;
    }

    public double getCritDamage()
    {
        return 0;
    }

    public double getPhysicalResist()
    {
        return 0;
    }

    public double getSpecialResist()
    {
        return 0;
    }


    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public void setMaxMana(int maxMana) {
        this.maxMana = maxMana;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }

    public int getAgility() {
        return agility;
    }

    public void setAgility(int agility) {
        this.agility = agility;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getCurrentExp() {
        return currentExp;
    }

    public void setCurrentExp(int currentExp) {
        this.currentExp = currentExp;
    }

    public int getMaxExp() {
        return maxExp;
    }

    public void setMaxExp(int maxExp) {
        this.maxExp = maxExp;
    }

    public boolean isDead() {
        return this.health <= 0;
    }

    public void modifyHealth(int magnitutde)
    {
        this.health += magnitutde;
    }

    public void modifyMaxHealth(int magnitutde)
    {
        this.maxHealth += magnitutde;
    }

    public void modifyMana(int magnitutde)
    {
        this.mana += magnitutde;
    }

    public void modifyMaxMana(int magnitutde)
    {
        this.maxMana += magnitutde;
    }

    public void modifyStrength(int magnitutde)
    {
        this.strength += magnitutde;
    }

    public void modifyAgility(int magnitutde)
    {
        this.agility += magnitutde;
    }

    public void modifyIntelligence(int magnitutde)
    {
        this.intelligence += magnitutde;
    }

    public void updateStats()
    {
        this.maxHealth = strength * 10;
        this.health = this.maxHealth;

        this.maxMana = intelligence * 10;
        this.mana = this.maxMana;

    }
}
