package project3.wmariett.game;

public interface Useable
{
    void Use(Character user, Character other);

    String getName();
    String getSpriteName();
    String getDescription();

    int getCost();

    String getUseType();

    String getTargetType();
}
