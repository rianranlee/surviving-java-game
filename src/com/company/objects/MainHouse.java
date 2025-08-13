package com.company.objects;

import javax.swing.*;
import java.awt.*;

public class MainHouse {
    private int houseLevel = 1;
    private Image image = new ImageIcon("image/mainHouse1.png").getImage();
    private int x = 400,y = 400;

    public int getHouseLevel() {
        return houseLevel;
    }

    public Image getImage() {
        return image;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
