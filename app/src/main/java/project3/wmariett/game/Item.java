package project3.wmariett.game;

import android.util.Log;

public class Item implements Useable
{
    private String name;
    private String description;

    private String spriteName;

    private Ability ability;

    public Item()
    {
        this.name = "Default Item";
        this.description = "Default Description";
        this.ability = new Ability();
        this.spriteName = "goku";
    }

    public Item(String name, String description, String spriteName, Ability ability)
    {
        this.name = name;
        this.description = description;
        this.ability = ability;
        this.spriteName = spriteName;

        this.ability.setCost(0);
        this.ability.setAbilityType(Ability.ABILITY_TYPE_NONE);
    }


    @Override
    public void Use(Character user, Character other)
    {
        Log.w(this.name + " Used", "User: " + user.getCharacterName() + " Other: " + other.getCharacterName());
        ability.Use(user, other);
        user.getItems().remove(this);
    }

    public Ability getAbility(){
        return this.ability;
    }

    public int getCost(){return this.ability.getCost();}

    @Override
    public String getUseType() {
        return ability.getUseType();
    }

    @Override
    public String getTargetType() {
        return ability.getTargetType();
    }

    public void setAbility(Ability ability){
        this.ability = ability;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSpriteName() {
        return spriteName;
    }

    public void setSpriteName(String spriteName) {
        this.spriteName = spriteName;
    }
}
