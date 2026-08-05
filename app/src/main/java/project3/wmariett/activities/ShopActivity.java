package project3.wmariett.activities;

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import project3.wmariett.R;
import project3.wmariett.game.Character;
import project3.wmariett.game.Item;
import project3.wmariett.util.DataManager;
import project3.wmariett.util.RowItem;

public class ShopActivity extends AppCompatActivity {

    Character player;
    ArrayList<Item> itemList;

    ListView shoppingList;
    TextView goldText;

    Button doneButton;

    ShopListAdapter shopListAdapter;

    private int tempItemCost = 50;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shop);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent data = getIntent();
        String characterName = data.getStringExtra("characterName");

        player = DataManager.loadPlayerCharacter(this, DataManager.filePathFromName(characterName));
        itemList = DataManager.loadAllItems(this);

        shoppingList = findViewById(R.id.ShopItemList);
        goldText = findViewById(R.id.ShopGoldText);
        doneButton = findViewById(R.id.ShopDoneButton);

        String totalGold = "Total Gold: " + player.getGold();
        goldText.setText(totalGold);

        doneButton.setOnClickListener(v -> {
            DataManager.savePlayerCharacter(this, player, DataManager.filePathFromName(characterName));
            Intent intent = new Intent(ShopActivity.this, GameActivity.class);
            intent.putExtra("characterName", characterName);
            startActivity(intent);
            //finish();
        });

        ArrayList<ShopItem> shopItems = new ArrayList<>();
        for(Item item : itemList)
        {
            int resId = getResources().getIdentifier(item.getSpriteName(), "drawable", getPackageName());
            ShopItem newItem = new ShopItem(item, item.getName(), resId, tempItemCost);
            shopItems.add(newItem);
        }

        shopListAdapter = new ShopListAdapter(this, shopItems);
        shoppingList.setAdapter(shopListAdapter);


        doneButton.setOnClickListener(v -> {
            DataManager.savePlayerCharacter(this, player, DataManager.filePathFromName(player.getCharacterName()));
            Intent intent = new Intent(ShopActivity.this, GameActivity.class);
            startActivity(intent);
            finish();

        });


    }

    private void updateGoldText()
    {
        String totalGold = "Total Gold: " + player.getGold();
        goldText.setText(totalGold);
    }


    class ShopListAdapter extends BaseAdapter
    {

        ArrayList<ShopItem> itemList;
        Context context;

        public ShopListAdapter(Context context, ArrayList<ShopItem> itemList)
        {
            this.context = context;
            this.itemList = itemList;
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
                listItem = LayoutInflater.from(context).inflate(R.layout.battleui_list_item, parent, false);
            }

            ShopItem rowItem = itemList.get(position);

            ImageView imageView = listItem.findViewById(R.id.BattleUIListItemImage);
            TextView nameText = listItem.findViewById(R.id.BattleUIListItemText);

            String lineText = rowItem.getName() + "\n" + "Cost: " + rowItem.getGoldCost() + " gold";
            nameText.setText(lineText);
            imageView.setImageResource(rowItem.getResId());


            listItem.setOnClickListener(v -> {

                if(player.getGold() < rowItem.getGoldCost())
                {
                    Toast.makeText(context, "Not enough gold.", Toast.LENGTH_SHORT).show();
                    return;
                }


                new AlertDialog.Builder(context)
                        .setTitle("Checkout")
                        .setMessage("Buy " + rowItem.getName() + " for " + rowItem.getGoldCost() + " gold?")
                        .setPositiveButton("Buy", (dialog, which) -> {
                            player.getItems().add(rowItem.getItem());
                            int newGoldTotal = player.getGold() - rowItem.getGoldCost();
                            player.setGold(newGoldTotal);

                            updateGoldText();

                        })
                        .setNegativeButton("Cancel", null)
                        .show();

            });


            return listItem;

        }
    }


    private class ShopItem
    {
        private Item item;
        private int resId;
        private String name;

        private int goldCost;

        public ShopItem(Item item, String name, int resId, int goldCost)
        {
            this.item = item;
            this.name = name;
            this.resId = resId;
            this.goldCost = goldCost;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Item getItem() {
            return item;
        }

        public void setItem(Item item) {
            this.item = item;
        }

        public int getResId() {
            return resId;
        }

        public void setResId(int resId) {
            this.resId = resId;
        }

        public int getGoldCost() {
            return goldCost;
        }

        public void setGoldCost(int goldCost) {
            this.goldCost = goldCost;
        }
    }
}