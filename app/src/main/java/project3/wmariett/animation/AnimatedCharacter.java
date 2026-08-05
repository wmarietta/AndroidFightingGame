package project3.wmariett.animation;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import project3.wmariett.game.Character;

public class AnimatedCharacter
{
    private String characterSprite;
    CharacterState state;

    private int width, height;
    private int bot, top;
    private Paint paint;

    private boolean flip;

    private int currentFrame;

    ArrayList<Bitmap> idleFrames;
    ArrayList<Bitmap> attackFrames;
    ArrayList<Bitmap> specialFrames;
    ArrayList<Bitmap> hurtFrames;


    public AnimatedCharacter(String characterSprite, Context context, int width, int height, CharacterState state)
    {
        this.characterSprite = characterSprite;

        this.height = height;
        this.width = width;
        this.state = state;

        idleFrames = new ArrayList<>();

        String idleFramesPrefix = characterSprite + "_" + "idle";
        idleFrames = getBitmapFramesByName(context, idleFramesPrefix, width, height);

        String attackFramesPrefix = characterSprite + "_" + "attack";
        attackFrames = getBitmapFramesByName(context, attackFramesPrefix, width, height);

        String specialFramesPrefix = characterSprite + "_" + "special";
        specialFrames = getBitmapFramesByName(context, specialFramesPrefix, width, height);

        currentFrame = 0;


        //this.bot = bottomPos;
        //this.top = topPos;
        //this.flip = flip;

        //int resId = context.getResources().getIdentifier(characterSprite, "drawable", context.getPackageName());
        //image = BitmapFactory.decodeResource(context.getResources(), resId);
        //image = Bitmap.createScaledBitmap(image, this.height, this.width, false);

    }

    public Bitmap getNextFrame()
    {
        if(state == CharacterState.IDLE)
        {
            return getIdleFrame();
        }

        if(state == CharacterState.SPECIAL)
        {
            return getSpecialFrame();
        }

        if(state == CharacterState.ATTACK)
        {
            return getAttackFrame();
        }

        return null;
    }

    private Bitmap getIdleFrame()
    {
        if(!idleFrames.isEmpty())
        {
            if (currentFrame >= idleFrames.size())
                currentFrame = 0;

            return idleFrames.get(currentFrame++);
        }

        return null;
    }

    private Bitmap getAttackFrame()
    {
        if(!attackFrames.isEmpty())
        {
            //one shot the attack frames
            if (currentFrame >= attackFrames.size()) {
                currentFrame = 0;
                state = CharacterState.IDLE;
                return getIdleFrame();
            }

            return attackFrames.get(currentFrame++);
        }

        return null;
    }

    private Bitmap getSpecialFrame()
    {
        if(!specialFrames.isEmpty())
        {
            //one shot the special frames
            if (currentFrame >= specialFrames.size()) {
                currentFrame = 0;
                state = CharacterState.IDLE;
                return getIdleFrame();
            }

            return specialFrames.get(currentFrame++);
        }

        return null;
    }

    public static ArrayList<Bitmap> getBitmapFramesByName(Context context, String spriteName, int width, int height) {
        ArrayList<Integer> frameIds = new ArrayList<>();
        ArrayList<Bitmap> frames = new ArrayList<>();

        int index = 0;

        while (true)
        {

            String frameName = spriteName + "_" + index;
            int resId = context.getResources().getIdentifier(frameName, "drawable", context.getPackageName());

            if (resId == 0)
                break;

            Log.w("Frame found", String.valueOf(resId));
            frameIds.add(resId);
            index++;
        }


        for (int resId : frameIds)
        {
            Bitmap frame = BitmapFactory.decodeResource(context.getResources(), resId);
            int targetWidth = width;
            int targetHeight = height;

            int originalWidth = frame.getWidth();
            int originalHeight = frame.getHeight();


            float widthRatio = (float) targetWidth / originalWidth;
            float heightRatio = (float) targetHeight / originalHeight;
            float scaleRatio = Math.min(widthRatio, heightRatio);


            int newWidth = (int) (originalWidth * scaleRatio);
            int newHeight = (int) (originalHeight * scaleRatio);

            frame = Bitmap.createScaledBitmap(frame, frame.getWidth()*width, frame.getHeight()*height, false);
            //frame = Bitmap.createScaledBitmap(frame, targetWidth, targetHeight, false);
            frames.add(frame);
        }



        return frames;
    }


    public void setState(CharacterState characterState)
    {
        state = characterState;
        currentFrame = 0;
    }
}

