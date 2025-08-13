package com.company.objects;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Fire {
    private Image [] fire = new Image[6];
    private int x = 1200;
    private int y = 600;
    private Timer timer;
    private Image fireDraw = new ImageIcon("image/fire0.png").getImage();

    public Image getFireDraw() {
        return fireDraw;
    }

    public void setFireDraw(Image fireDraw) {
        this.fireDraw = fireDraw;
    }

    public int getIi() {
        return ii;
    }

    public void setIi(int ii) {
        this.ii = ii;
    }

    int ii = 0;
    public Fire() {
        for (int i = 0; i < 6; i++) {
            fire[i] = new ImageIcon("image/fire"+ i +".png").getImage();
        }
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (ii<fire.length-1) {
                    ii++;
                }
                else {
                    ii=0;
                }
                fireDraw = fire[ii];

            }
        });
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Image[] getFire() {
        return fire;
    }

    public Timer getTimer() {
        return timer;
    }

    public void setFire(Image[] fire) {
        this.fire = fire;
    }

    public void setTimer(Timer timer) {
        this.timer = timer;
    }
}
