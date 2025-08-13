package com.company.objects;

import javax.swing.*;
import java.awt.*;

public class Mine {
    public static boolean isNearMountain = false;
    private  Image mountainImage = new ImageIcon("image/mountain.png").getImage();
    private  int x = 20,y = 0;

    public boolean isNearMountain() {
        return isNearMountain;
    }

    public Image getMountainImage() {
        return mountainImage;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setNearMountain(boolean nearMountain) {
        isNearMountain = nearMountain;
    }

    public void setMountainImage(Image mountainImage) {
        this.mountainImage = mountainImage;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
