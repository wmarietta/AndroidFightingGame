package project3.wmariett.activities;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import project3.wmariett.R;
import project3.wmariett.util.RowItem;
import project3.wmariett.game.Ability;
import project3.wmariett.game.Item;
import project3.wmariett.util.DataManager;
import project3.wmariett.game.Character;

public class CharacterCreateActivity extends AppCompatActivity {

    EditText characterNameEditText;
    ListView characterSpriteView;
    ListView startingAbilityView;
    ListView startingItemView;

    Button createCharacterButton;

    RowItem selectedCharacterSprite = null;
    RowItem selectedItem = null;
    RowItem selectedAbility = null;




    ArrayList<RowItem> startingSpriteData;
    ArrayList<RowItem> startingAbilityData;

    ArrayList<RowItem> startingItemData;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_character_create);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        characterNameEditText = findViewById(R.id.CharacterCreationNameEditText);
        characterSpriteView = findViewById(R.id.CharacterCreationSpriteSelectView);
        startingAbilityView = findViewById(R.id.CharacterAbilitySelectView);
        startingItemView = findViewById(R.id.CharacterItemSelectView);
        createCharacterButton = findViewById(R.id.CharacterCreationCreateCharacterButton);


        startingSpriteData = new ArrayList<RowItem>();
        RowItem newCharacter = new RowItem("Goku", R.drawable.goku);
        startingSpriteData.add(newCharacter);

        RowItem newCharacter2 = new RowItem("Vegeta", R.drawable.vegeta);
        startingSpriteData.add(newCharacter2);

        startingAbilityData = new ArrayList<RowItem>();
        RowItem newAbility = new RowItem("Ki Blast", R.drawable.ki_blast);
        startingAbilityData.add(newAbility);

        startingItemData = new ArrayList<RowItem>();
        RowItem newItem = new RowItem("Health Potion", R.drawable.health_potion);
        startingItemData.add(newItem);

        ItemSelectAdapter characterSpriteAdapter = new ItemSelectAdapter(getBaseContext(), startingSpriteData, 0);
        ItemSelectAdapter abilityAdapter = new ItemSelectAdapter(getBaseContext(), startingAbilityData, 1);
        ItemSelectAdapter itemAdapter = new ItemSelectAdapter(getBaseContext(), startingItemData, 2);

        characterSpriteView.setAdapter(characterSpriteAdapter);
        startingAbilityView.setAdapter(abilityAdapter);
        startingItemView.setAdapter(itemAdapter);



        createCharacterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createCharacter();
            }
        });

    }


    void createCharacter()
    {
        //create character object
        //save character to database
        //finish




        String name = characterNameEditText.getText().toString();
        if(name.trim().isEmpty())
        {
            Toast.makeText(this, "Name cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        String selectedImage = getResources().getResourceEntryName(selectedCharacterSprite.getImageRes());


        String selectedAbilityName = selectedAbility == null ? startingAbilityData.get(0).getName() :  selectedAbility.getName();
        String selectedItemName = selectedAbility == null ? startingItemData.get(0).getName() :  selectedItem.getName();

        Ability chosenAbility = DataManager.loadAbility(this, DataManager.filePathFromName(selectedAbilityName));
        Ability basicAttack = DataManager.loadAbility(this, DataManager.filePathFromName("Attack"));
        Ability flee = DataManager.loadAbility(this, DataManager.filePathFromName("Flee"));

        ArrayList<Ability> abilities = new ArrayList<Ability>();
        abilities.add(basicAttack);
        abilities.add(chosenAbility);
        abilities.add(flee);

        Item chosenItem = DataManager.loadItem(this, DataManager.filePathFromName(selectedItemName));
        ArrayList<Item> items = new ArrayList<Item>();
        items.add(chosenItem);

        Character newCharacter = new Character(name, selectedImage, abilities, items);


        DataManager.savePlayerCharacter(this, newCharacter, DataManager.filePathFromName(newCharacter.getCharacterName()));
        finish();
    }


    private class ItemSelectAdapter extends BaseAdapter
    {
        ArrayList<RowItem> itemList;
        Context context;
        int selectFlag = -1;


        public ItemSelectAdapter(Context context, ArrayList<RowItem> itemList, int selectFlag)
        {
            this.itemList = itemList;
            this.context = context;
            this.selectFlag = selectFlag;
        }

        public ItemSelectAdapter(Context context, int selectFlag)
        {
            itemList = new ArrayList<RowItem>();
            this.context = context;
            this.selectFlag = selectFlag;
        }

        public void addItem(RowItem newItem)
        {
            itemList.add(newItem);
            notifyDataSetChanged();
        }



        @Override
        public int getCount() {
            return itemList.size();
        }

        @Override
        public Object getItem(int position) {
            return itemList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View listItem = convertView;
            if(listItem == null)
            {
                listItem = LayoutInflater.from(context).inflate(R.layout.image_row_item, parent, false);
            }

            RowItem rowItem = itemList.get(position);

            ImageView imageView = listItem.findViewById(R.id.item_image);
            TextView nameText = listItem.findViewById(R.id.item_name);

            nameText.setText(rowItem.getName());
            imageView.setImageResource(rowItem.getImageRes());

            if(selectFlag == 0)
                listItem.setOnClickListener(spriteSelectListener(rowItem));
            else if (selectFlag == 1)
                listItem.setOnClickListener(abilitySelectListener(rowItem));
            else if(selectFlag == 2)
                listItem.setOnClickListener(itemSelectListener(rowItem));


            return listItem;

        }
    }

    private final View.OnClickListener spriteSelectListener(RowItem item)
    {
        return new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getBaseContext(), item.getName() + " selected", Toast.LENGTH_SHORT).show();
                selectedCharacterSprite = item;
            }
        };
    }

    private final View.OnClickListener itemSelectListener(RowItem item)
    {
        return new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getBaseContext(), item.getName() + " selected", Toast.LENGTH_SHORT).show();
                selectedItem = item;
            }
        };
    }

    private final View.OnClickListener abilitySelectListener(RowItem item)
    {
        return new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getBaseContext(), item.getName() + " selected", Toast.LENGTH_SHORT).show();
                selectedAbility = item;
            }
        };
    }


}