package project3.wmariett.animation;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

public class Background
{

    public float x;
    public float y;
    public Bitmap image;

    public Background(int screenX, int screenY, Resources resources, int resId)
    {
        image = BitmapFactory.decodeResource(resources, resId);
        image = Bitmap.createScaledBitmap(image, screenX, screenY, false);
    }
}
