package project3.wmariett.fragments.battle;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;

import project3.wmariett.R;
import project3.wmariett.animation.BattleView;
import project3.wmariett.animation.CharacterObject;
import project3.wmariett.animation.GameObject;
import project3.wmariett.game.Character;
import project3.wmariett.game.Useable;


public class BattleGraphicsFragment extends Fragment {


    BattleView battleView;

    Character player;
    Character npc;

    public BattleGraphicsFragment() {
        // Required empty public constructor
    }

    public static BattleGraphicsFragment newInstance(String param1, String param2) {
        BattleGraphicsFragment fragment = new BattleGraphicsFragment();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    public void initScreenSize(int screenX, int screenY)
    {
        battleView.init(screenX, screenY);
    }

    public void initCharacters(Character player, Character npc)
    {
        this.player = player;
        this.npc = npc;

        //CharacterObject playerCO = new CharacterObject(player);
        //CharacterObject npcCO = new CharacterObject(npc);

        battleView.initCharacters(player, npc);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_battle_graphics, container, false);


        battleView = view.findViewById(R.id.BattleView);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        battleView.resume();
    }

    @Override
    public void onPause() {
        super.onPause();

        battleView.pause();
    }

    public void characterAction(Character user, Useable useable)
    {
        battleView.characterAction(user, useable);
    }
}