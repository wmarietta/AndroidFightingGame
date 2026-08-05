package project3.wmariett.util;

public class RowItem
{
    private String name;
    private int imageRes;

    public RowItem(String name, int imageRes)
    {
        this.name = name;
        this.imageRes = imageRes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImageRes() {
        return imageRes;
    }

    public void setImageRes(int imageRes) {
        this.imageRes = imageRes;
    }
}
