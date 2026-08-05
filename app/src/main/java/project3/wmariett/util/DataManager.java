package project3.wmariett.util;

import project3.wmariett.game.Ability;
import project3.wmariett.game.Item;
import project3.wmariett.game.Stats;
import project3.wmariett.game.Character;
import android.content.Context;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class DataManager
{

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private static final HashMap<String, Ability> abilityCache = new HashMap<>();
    private static final HashMap<String, Item> itemCache = new HashMap<>();
    private static final HashMap<String, Character> characterCache = new HashMap<>();


    public static Ability loadAbility(Context context, String fileName)
    {

        //fileName = filePathFromName(fileName);

        if (abilityCache.containsKey(fileName))
        {
            return copy(abilityCache.get(fileName), Ability.class);
        }


        try (InputStream inputStream = context.getAssets().open("json/abilities/" + fileName))
        {

            Ability ability = gson.fromJson(new InputStreamReader(inputStream), Ability.class);
            abilityCache.put(fileName, ability);
            return copy(ability, Ability.class);
        }

        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }


    public static ArrayList<Item> loadAllItems(Context context) {

        ArrayList<Item> items = new ArrayList<>();

        try {
            String[] files = context.getAssets().list("json/items");

            if (files == null)
            {
                return items;
            }

            for (String fileName : files)
            {
                if (!fileName.endsWith(".json"))
                    continue;

                Item item = loadItem(context, fileName);
                if (item != null)
                {
                    items.add(item);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }



    public static Item loadItem(Context context, String fileName)
    {

        //fileName = filePathFromName(fileName);
        //Log.w("ITEM", "Loading ability file: " + fileName);

        if (itemCache.containsKey(fileName))
        {
            return copy(itemCache.get(fileName), Item.class);
        }



        try (InputStream inputStream = context.getAssets().open("json/items/" + fileName))
        {

            ItemRaw itemRaw = gson.fromJson(new InputStreamReader(inputStream), ItemRaw.class);
            //Log.w("ABILITY", "Loading ability file: " + itemRaw.ability);
            Ability ability = null;
            if (itemRaw.ability != null) {
                //Log.w("ABILITY", "Loading ability file: " + itemRaw.ability);
                ability = loadAbility(context, itemRaw.ability);
                //Log.w("ABILITY", "Loaded " + ability.getName());
            }



            Item item = new Item();
            item.setName(itemRaw.name);
            item.setDescription(itemRaw.description);
            item.setSpriteName(itemRaw.spriteName);
            item.setAbility(ability);

            itemCache.put(fileName, item);
            return copy(item, Item.class);

        }

        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }

    public static ArrayList<Character> loadAllPlayerCharacters(Context context)
    {
        ArrayList<Character> characters = new ArrayList<>();

        File dir = new File(context.getFilesDir(), "players");
        if (!dir.exists() || !dir.isDirectory())
        {
            return characters;
        }

        File[] files = dir.listFiles((f, name) -> name.endsWith(".json"));
        if (files == null)
            return characters;

        for (File file : files)
        {
            String fileName = file.getName();
            Character character = loadPlayerCharacter(context, fileName);
            if (character != null)
            {
                characters.add(character);
            }
        }

        return characters;
    }


    public static Character loadPlayerCharacter(Context context, String fileName)
    {


        File file = new File(context.getFilesDir(), "players/" + fileName);
        if (!file.exists())
        {
            return null;
        }

        try {
            System.out.println("Loading JSON from: " + file.getAbsolutePath());
            System.out.println(new String(java.nio.file.Files.readAllBytes(file.toPath())));
        } catch (IOException e) {
            e.printStackTrace();
        }


        if (characterCache.containsKey(fileName))
        {
            return copy(characterCache.get(fileName), Character.class);
        }


        try (FileReader reader = new FileReader(file))
        {

            CharacterRaw raw = gson.fromJson(reader, CharacterRaw.class);


            ArrayList<Ability> abilities = new ArrayList<>();
            if (raw.abilities != null)
            {
                for (String abilityFile : raw.abilities)
                {
                    Ability ability = loadAbility(context, abilityFile);
                    if (ability != null)
                        abilities.add(ability);
                }
            }


            ArrayList<Item> items = new ArrayList<>();
            if (raw.items != null)
            {
                for (String itemFile : raw.items)
                {
                    Item item = loadItem(context,  itemFile);
                    if (item != null)
                        items.add(item);
                }
            }


            Character character = new Character();
            character.setCharacterName(raw.characterName);
            character.setSpriteName(raw.spriteName);
            character.setStats(raw.stats);
            character.setAbilities(abilities);
            character.setItems(items);
            character.setGold(raw.gold);

            characterCache.put(fileName, character);
            return character;

        }

        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }


    public static Character loadNPC(Context context, String fileName)
    {

        String assetPath = "json/npcs/" + fileName;


        try (InputStream inputStream = context.getAssets().open(assetPath))
        {
            CharacterRaw raw = gson.fromJson(new InputStreamReader(inputStream), CharacterRaw.class);

            ArrayList<Ability> abilities = new ArrayList<>();
            if (raw.abilities != null)
            {
                for (String abilityFile : raw.abilities)
                {
                    Ability ability = loadAbility(context, abilityFile);
                    if (ability != null)
                        abilities.add(ability);
                }
            }


            ArrayList<Item> items = new ArrayList<>();
            if (raw.items != null)
            {
                for (String itemFile : raw.items)
                {
                    Item item = loadItem(context, itemFile);
                    if (item != null)
                        items.add(item);
                }
            }


            Character character = new Character();
            character.setCharacterName(raw.characterName);
            character.setSpriteName(raw.spriteName);
            character.setStats(raw.stats);
            character.setAbilities(abilities);
            character.setItems(items);
            character.setGold(raw.gold);

            return character;

        }

        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }


    public static void savePlayerCharacter(Context context, Character character, String fileName)
    {

        File dir = new File(context.getFilesDir(), "players");
        if (!dir.exists())
        {
            dir.mkdirs();
        }

        File file = new File(dir, fileName);
        try (FileWriter writer = new FileWriter(file, false))
        {

            CharacterRaw characterRaw = new CharacterRaw();
            characterRaw.characterName = character.getCharacterName();
            characterRaw.spriteName = character.getSpriteName();
            characterRaw.stats = character.getStats();
            characterRaw.gold = character.getGold();

            ArrayList<String> abilityFiles = new ArrayList<>();
            if (character.getAbilities() != null)
            {
                for (Ability ability : character.getAbilities())
                {
                    abilityFiles.add(filePathFromName(ability.getName()));
                }
            }

            characterRaw.abilities = abilityFiles;


            ArrayList<String> itemFiles = new ArrayList<>();
            if (character.getItems() != null)
            {
                for (Item item : character.getItems())
                {
                    itemFiles.add(filePathFromName(item.getName()));
                }
            }

            characterRaw.items = itemFiles;

            gson.toJson(characterRaw, writer);

            characterCache.put(fileName, character);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static boolean deletePlayerCharacter(Context context, String fileName)
    {
        File dir = new File(context.getFilesDir(), "players");
        if (!dir.exists())
            return false;

        File file = new File(dir, fileName);
        if (!file.exists())
            return false;

        boolean deleted = file.delete();
        if(deleted)
            characterCache.remove(fileName);

        return deleted;
    }


    public static String filePathFromName(String name)
    {
        return name.toLowerCase().replace(" ", "_") + ".json";
    }

    private static <T> T copy(T object, Class<T> theClass)
    {
        String json = gson.toJson(object);
        return gson.fromJson(json, theClass);
    }

    public static class CharacterRaw {
        public String spriteName;
        public String characterName;
        public Stats stats;

        public ArrayList<String> abilities;
        public ArrayList<String> items;

        public int gold;
    }

    private static class ItemRaw {
        String name;
        String description;
        String spriteName;
        String ability;
    }
}
