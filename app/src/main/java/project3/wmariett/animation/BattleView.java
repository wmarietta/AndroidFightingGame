package project3.wmariett.animation;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import project3.wmariett.R;
import project3.wmariett.game.Ability;
import project3.wmariett.game.Character;
import project3.wmariett.game.Useable;

public class BattleView extends SurfaceView implements Runnable {

    private Thread gameThread;
    private boolean isRunning;

    private static long FPS_TARGET = 12;
    private static long SLEEP_TIME = 1000 / FPS_TARGET;

    private int screenX;
    private int screenY;

    private Background background;
    private Paint paint;

    private ConcurrentHashMap<String, GameObject> gameObjects;


    private Character player;
    private Character npc;

    private CharacterObject playerCO;
    private CharacterObject npcCO;

    private static int goId = 0;


    public BattleView(Context context) {
        super(context);

        this.gameObjects = new ConcurrentHashMap<>();
        this.paint = new Paint();

    }

    public BattleView(Context context, AttributeSet attrs)
    {
        super(context, attrs);

        this.gameObjects = new ConcurrentHashMap<>();
        this.paint = new Paint();
    }

    public void init(int screenX, int screenY)
    {
        this.screenX = screenX;
        this.screenY = screenY;
        this.background = new Background(screenX, screenY, getResources(), R.drawable.skyislands);
    }

    @Override
    public void run() {

        while (isRunning)
        {
            update();
            draw();
            sleep();
        }

    }

    public void update()
    {
        ArrayList<String> objectsToRemove = new ArrayList<>();
        for (Map.Entry<String, GameObject> entry : gameObjects.entrySet())
        {
            GameObject go = entry.getValue();
            if(!go.isAlive)
                objectsToRemove.add(entry.getKey());

            go.OnUpdate();
        }

        if(!objectsToRemove.isEmpty())
        {
            for(String name : objectsToRemove)
            {
                gameObjects.remove(name);
            }
        }

    }

    public void draw()
    {

        if(!getHolder().getSurface().isValid())
            return;

        Canvas canvas = getHolder().lockCanvas();


        canvas.drawBitmap(background.image, background.x, background.y, paint);

        if(gameObjects.isEmpty()){
            getHolder().unlockCanvasAndPost(canvas);
            return;
        }


        for (Map.Entry<String, GameObject> entry : gameObjects.entrySet())
        {
            GameObject go = entry.getValue();
            go.OnDraw(canvas);
        }

        getHolder().unlockCanvasAndPost(canvas);
    }
    public void sleep()
    {
        try {
            Thread.sleep(SLEEP_TIME);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void resume()
    {
        isRunning = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void pause()
    {
        try {
            isRunning = false;
            gameThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }



    }

    public void initCharacters(Character player, Character npc)
    {
        this.player = player;
        this.npc = npc;

        //int charWidth = 300;
        //int charHeight = 300;
        int charScale = 2;
        //int charScale = 2;

        int charWidth = 325;
        int charHeight = 325;

        int xOffset = (int) (charWidth * 1);
        int yOffset = (int) (charHeight * .5);


        //Character character, Context context, int width, int height, int bottomPos, int topPos
        //playerCO = new CharacterObject(player, getContext(), charWidth,  charHeight, 10, (int) screenY/2 + yOffset, false);
        //npcCO = new CharacterObject(npc, getContext(), charWidth, charHeight, screenX - xOffset,screenY/2 + yOffset,  true);

        playerCO = new CharacterObject(player, getContext(), charScale,  charScale, 10, (int) screenY/2 + yOffset, false);
        npcCO = new CharacterObject(npc, getContext(), charScale, charScale, screenX - xOffset,screenY/2 + yOffset,  true);

        gameObjects.put(player.getCharacterName(), playerCO);
        gameObjects.put(npc.getCharacterName(), npcCO);

    }

    public void characterAction(Character user, Useable useable)
    {
        CharacterObject userCO = user.equals(player) ? playerCO : npcCO;
        CharacterObject otherCO = user.equals(player) ? npcCO : playerCO;


        String targetType = useable.getTargetType();
        if(targetType.equals(Ability.ABILITY_TYPE_NONE))
            return;


        String useType = useable.getUseType();

        if(useType.equals(Ability.ABILITY_TYPE_SPECIAL))
        {
            ProjectileObject projectile = new ProjectileObject(getContext(), useable, userCO, otherCO);
            gameObjects.put(useable.getName() + goId++, projectile);
        }



        CharacterState newState = useType.equals(Ability.ABILITY_TYPE_PHYSICAL) ? CharacterState.ATTACK : CharacterState.SPECIAL;
        userCO.setState(newState);


    }
}
