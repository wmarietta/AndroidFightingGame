package project3.wmariett.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import project3.wmariett.R;
import project3.wmariett.util.RowItem;
import project3.wmariett.game.Character;
import project3.wmariett.util.DataManager;

public class CharacterSelectActivity extends AppCompatActivity {

    Button characterCreateButton;
    ListView characterListView;

    ArrayList<Character> characterArrayList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_character_select);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        characterCreateButton = findViewById(R.id.CharacterSelectNewCharacterButton);
        characterCreateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CharacterSelectActivity.this, CharacterCreateActivity.class);
                startActivity(intent);
            }
        });


        characterListView = findViewById(R.id.CharacterSelectListView);
        characterArrayList = DataManager.loadAllPlayerCharacters(this);


        ArrayList<RowItem> rowItems = new ArrayList<RowItem>();
        for(Character character : characterArrayList)
        {
            String spriteFile = character.getSpriteName() + ".png";
            int resId = getResources().getIdentifier(character.getSpriteName(), "drawable", getPackageName());
            RowItem newItem = new RowItem(character.getCharacterName(), resId);

            rowItems.add(newItem);
        }

        CharacterSelectAdapter selectAdapter = new CharacterSelectAdapter(this, rowItems, 0);
        characterListView.setAdapter(selectAdapter);


    }

    @Override
    protected void onResume() {
        super.onResume();

        characterArrayList = DataManager.loadAllPlayerCharacters(this);
        ArrayList<RowItem> rowItems = new ArrayList<RowItem>();
        for(Character character : characterArrayList)
        {
            String spriteFile = character.getSpriteName() + ".png";
            int resId = getResources().getIdentifier(character.getSpriteName(), "drawable", getPackageName());
            RowItem newItem = new RowItem(character.getCharacterName(), resId);

            rowItems.add(newItem);
            Log.w("Character Loading:", newItem.getName());
        }

        CharacterSelectAdapter selectAdapter = new CharacterSelectAdapter(this, rowItems, 0);
        characterListView.setAdapter(selectAdapter);

    }


    private class CharacterSelectAdapter extends BaseAdapter
    {
        ArrayList<RowItem> itemList;
        Context context;
        int selectFlag = -1;


        public CharacterSelectAdapter(Context context, ArrayList<RowItem> itemList, int selectFlag)
        {
            this.itemList = itemList;
            this.context = context;
            this.selectFlag = selectFlag;
        }

        public CharacterSelectAdapter(Context context, int selectFlag)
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

        public void removeItem(RowItem item)
        {
            itemList.remove(item);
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

            listItem.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v)
                {
                    new AlertDialog.Builder(context)
                            .setTitle("Delete Character?")
                            .setMessage("Are you sure you want to delete this character?")
                            .setPositiveButton("Yes", (dialog, which) -> {
                                DataManager.deletePlayerCharacter(context, DataManager.filePathFromName(rowItem.getName()));
                                removeItem(rowItem);
                            })
                            .setNegativeButton("No", null)
                            .show();

                    return true;
                }
            });

            listItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    //Toast.makeText(v.getContext(), rowItem.getName() + " selected.", Toast.LENGTH_SHORT).show();
                    new AlertDialog.Builder(context)
                            .setTitle("Select Character?")
                            .setMessage("Are you sure you want to select this character?")
                            .setPositiveButton("Yes", (dialog, which) -> {
                                Intent intent = new Intent(context, GameActivity.class);
                                intent.putExtra("characterName", rowItem.getName());
                                startActivity(intent);

                            })
                            .setNegativeButton("No", null)
                            .show();
                }
            });


            return listItem;

        }
    }
}