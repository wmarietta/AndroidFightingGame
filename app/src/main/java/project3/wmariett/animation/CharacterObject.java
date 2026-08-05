package project3.wmariett.animation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Log;

import project3.wmariett.game.Character;

public class CharacterObject extends GameObject
{

    private int width, height;
    private int bot, top;
    private Paint paint;

    boolean flip;

    Bitmap image;
    //private int resId;

    AnimatedCharacter animation;

    float xSpawnPoint, ySpawnPoint;

    public CharacterObject(Character character, Context context, int width, int height, int bottomPos, int topPos, boolean flip)
    {
        this.height = height;
        this.width = width;
        this.bot = bottomPos;
        this.top = topPos;
        this.flip = flip;



        this.paint = new Paint();

        int resId = context.getResources().getIdentifier(character.getSpriteName(), "drawable", context.getPackageName());
        image = BitmapFactory.decodeResource(context.getResources(), resId);
        image = Bitmap.createScaledBitmap(image, this.height, this.width, false);

        animation = new AnimatedCharacter(character.getSpriteName(), context, this.width, this.height, CharacterState.IDLE);


        this.xSpawnPoint = image.getWidth() + 10 + bot;
        this.ySpawnPoint = image.getHeight() + top + 100;
        //this.ySpawnPoint = 0;

        if(flip)
            xSpawnPoint = bot - 10 - image.getWidth();

    }

    @Override
    public void OnUpdate() {

    }

    @Override
    public void OnDraw(Canvas canvas) {

        Bitmap currentFrame = animation.getNextFrame();
        if(currentFrame == null) {
            currentFrame = image;
        }

        canvas.save();

        if (flip) {
            canvas.scale(-1f, 1f, bot + currentFrame.getWidth() / 2f, top + currentFrame.getHeight() / 2f);
        }


        canvas.drawBitmap(currentFrame, bot, top, paint);
        canvas.restore();

    }

    public void setState(CharacterState characterState)
    {
        animation.setState(characterState);
    }
}
