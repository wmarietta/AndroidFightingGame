package project3.wmariett.animation;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;

import project3.wmariett.game.Useable;

public class ProjectileObject extends GameObject
{

    String spriteName;
    Bitmap sprite;
    //public boolean isAlive = true;

    private float x,y;
    private float targetX, targetY;

    private float dirX, dirY;

    private boolean flipped;

    private float speed = 10;

    public ProjectileObject(Context context,  Useable useable, CharacterObject user, CharacterObject target)
    {
        this.spriteName = useable.getSpriteName();
        int resId = context.getResources().getIdentifier(spriteName, "drawable", context.getPackageName());
        sprite = BitmapFactory.decodeResource(context.getResources(), resId);
        sprite = Bitmap.createScaledBitmap(sprite, sprite.getWidth()*2, sprite.getHeight()*2, false);

        this.x = user.xSpawnPoint;
        this.y = user.ySpawnPoint;
        this.flipped = user.flip;

        targetX = target.xSpawnPoint;
        targetY = target.ySpawnPoint;

        float dx = targetX - user.xSpawnPoint;
        float dy = targetY - user.ySpawnPoint;
        float length = (float) Math.sqrt(dx*dx + dy*dy);

        dirX = dx / length;
        dirY = dy / length;

        speed = length / 8;

    }

    @Override
    public void OnUpdate()
    {
        if (!isAlive)
            return;

        if((x >= targetX && !flipped) || (x <= targetX && flipped)) {
            Log.w("Target XY", "projectile reached target");
            isAlive = false;
            return;
        }


        x += dirX * speed;
        y += dirY * speed;

    }

    @Override
    public void OnDraw(Canvas canvas)
    {
        if (!isAlive)
            return;

        canvas.save();

        if (flipped) {
            canvas.scale(-1f, 1f, x + sprite.getWidth() / 2f, y + sprite.getHeight() / 2f);
        }
        canvas.drawBitmap(sprite, x, y, null);

        canvas.restore();
    }

}
