package project3.wmariett.fragments.battle;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;


import java.util.ArrayList;

import project3.wmariett.R;
import project3.wmariett.activities.BattleActivity;
import project3.wmariett.game.Ability;
import project3.wmariett.game.Battle;
import project3.wmariett.game.Character;
import project3.wmariett.game.Useable;
import project3.wmariett.game.Item;



public class BattleUIFragment extends Fragment {


    BattleActivity battleActivity;


    TextView playerName;
    TextView playerLevel;
    ProgressBar playerHealthBar;
    ProgressBar playerManaBar;


    TextView npcName;
    TextView npcLevel;
    ProgressBar npcHealthBar;
    ProgressBar npcManaBar;



    ListView abilityListView;
    ListView itemListView;

    Button fleeButton;


    Character playerCharacter;
    Character npcCharacter;

    BattleListAdapter abilityBattleListAdapter;
    BattleListAdapter itemBattleListAdapter;




    public BattleUIFragment() {
        // Required empty public constructor
    }

    public static BattleUIFragment newInstance(String param1, String param2) {
        BattleUIFragment fragment = new BattleUIFragment();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
    }

    public void setCharacters(Character player, Character npc)
    {
        this.playerCharacter = player;
        this.npcCharacter = npc;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        battleActivity = (BattleActivity) context;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    @Override
    public void onStart() {
        super.onStart();

        initUIInfo();

        new AlertDialog.Builder(getContext())
                .setTitle("Start Battle")
                .setMessage("Are you ready to battle?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    battleActivity.beginBattle();
                })
                .show();

    }

    private void initUIInfo() {

        playerName.setText(playerCharacter.getCharacterName());
        playerLevel.setText("Lv: " + playerCharacter.getStats().getLevel());


        playerHealthBar.setMax(playerCharacter.getStats().getMaxHealth());
        playerHealthBar.setProgress(playerCharacter.getStats().getHealth());

        playerManaBar.setMax(playerCharacter.getStats().getMaxMana());
        playerManaBar.setProgress(playerCharacter.getStats().getMana());



        npcName.setText(npcCharacter.getCharacterName());
        npcLevel.setText("Lv: " + npcCharacter.getStats().getLevel());


        npcHealthBar.setMax(npcCharacter.getStats().getMaxHealth());
        npcHealthBar.setProgress(npcCharacter.getStats().getHealth());

        npcManaBar.setMax(npcCharacter.getStats().getMaxMana());
        npcManaBar.setProgress(npcCharacter.getStats().getMana());


        ArrayList<BattleListItem> abilityList = new ArrayList<>();
        ArrayList<BattleListItem> itemList = new ArrayList<>();

        for(Ability ability : playerCharacter.getAbilities())
        {
            Log.w("Ability:", ability.getName());
            BattleListItem listItem = new BattleListItem(ability.getName(), ability.getSpriteName(), ability);
            abilityList.add(listItem);
        }

        for(Item item : playerCharacter.getItems())
        {
            Log.w("Item:", item.getName());
            BattleListItem listItem = new BattleListItem(item.getName(), item.getSpriteName(), item);
            itemList.add(listItem);

        }

        abilityBattleListAdapter = new BattleListAdapter(getContext(), abilityList);
        itemBattleListAdapter = new BattleListAdapter(getContext(), itemList);

        abilityListView.setAdapter(abilityBattleListAdapter);
        itemListView.setAdapter(itemBattleListAdapter);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_battle_ui, container, false);

        playerName = view.findViewById(R.id.BattleUIPlayerName);
        playerLevel = view.findViewById(R.id.BattleUIPlayerLevel);
        playerHealthBar = view.findViewById(R.id.BattleUIPlayerHealthBar);
        playerManaBar = view.findViewById(R.id.BattleUIPlayerManaBar);

        npcName = view.findViewById(R.id.BattleUINPCName);
        npcLevel = view.findViewById(R.id.BattleUINPCLevel);
        npcHealthBar = view.findViewById(R.id.BattleUINPCHealthBar);
        npcManaBar = view.findViewById(R.id.BattleUINPCManaBar);

        abilityListView = view.findViewById(R.id.BattleUIAbilityList);
        itemListView = view.findViewById(R.id.BattleUIItemList);


        return view;
    }


    private void handleActionResult(String result, Useable useableAction)
    {
        updateUI();
        if(result.equals(Battle.BATTLE_OVER))
        {
            battleActivity.endBattle();
            return;
        }

        if(result.equals(Battle.NOT_TURN))
        {
            Toast.makeText(getContext(), "It is not your turn.", Toast.LENGTH_SHORT).show();
            return;
        }

        if(result.equals(Battle.NOT_ENOUGH_MANA))
        {
            Toast.makeText(getContext(), "Not enough mana.", Toast.LENGTH_SHORT).show();
            return;
        }

        updateUI();
        battleActivity.NPCTurn();
    }

    public void updateUI()
    {
        //playerHealthBar.setMax(playerCharacter.getStats().getMaxHealth());
        playerHealthBar.setProgress(battleActivity.getBattle().getPlayer().getStats().getHealth());

        //playerManaBar.setMax(playerCharacter.getStats().getMaxMana());
        playerManaBar.setProgress(battleActivity.getBattle().getPlayer().getStats().getMana());

        //npcHealthBar.setMax(npcCharacter.getStats().getMaxHealth());
        npcHealthBar.setProgress(npcCharacter.getStats().getHealth());

        //npcManaBar.setMax(npcCharacter.getStats().getMaxMana());
        npcManaBar.setProgress(npcCharacter.getStats().getMana());


        ArrayList<BattleListItem> itemList = new ArrayList<>();
        for(Item item : playerCharacter.getItems())
        {
            Log.w("Item:", item.getName());
            BattleListItem listItem = new BattleListItem(item.getName(), item.getSpriteName(), item);
            itemList.add(listItem);
        }

        itemListView.setAdapter(itemBattleListAdapter);
        itemBattleListAdapter = new BattleListAdapter(getContext(), itemList);

    }


    private class BattleListAdapter extends BaseAdapter {
        ArrayList<BattleListItem> itemList;
        Context context;


        public BattleListAdapter(Context context, ArrayList<BattleListItem> itemList)
        {
            this.context = context;
            this.itemList = itemList;

        }


        public void addItem(BattleListItem newItem) {
            itemList.add(newItem);
            notifyDataSetChanged();
        }

        public void removeItem(BattleListItem item) {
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
            if (listItem == null) {
                listItem = LayoutInflater.from(context).inflate(R.layout.battleui_list_item, parent, false);
            }

            BattleListItem rowItem = itemList.get(position);

            ImageView imageView = listItem.findViewById(R.id.BattleUIListItemImage);
            TextView nameText = listItem.findViewById(R.id.BattleUIListItemText);

            nameText.setText(rowItem.getName());
            int resId = getResources().getIdentifier(rowItem.getSpriteName(), "drawable", context.getPackageName());
            imageView.setImageResource(resId);

            listItem.setOnClickListener(v -> {
                String result = battleActivity.PerformAction(playerCharacter, rowItem.object);
                handleActionResult(result, rowItem.object);
            });

            listItem.setOnLongClickListener(v -> {
                new AlertDialog.Builder(context)
                        .setTitle("Details")
                        .setMessage(rowItem.getObject().getDescription())
                        .setPositiveButton("Done", (dialog, which) -> {

                        })
                        .show();


                return true;
            });



            return listItem;

        }
    }



    private class BattleListItem
    {
        private String name;
        private String spriteName;
        private String description;

        private Useable object;

        public BattleListItem(String name, String spriteName, Useable object)
        {
            this.name = name;
            this.spriteName = spriteName;
            this.object = object;
        }


        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getSpriteName() {
            return spriteName;
        }

        public void setSpriteName(String spriteName) {
            this.spriteName = spriteName;
        }

        public Useable getObject() {
            return object;
        }

        public void setObject(Useable object) {
            this.object = object;
        }
    }



}