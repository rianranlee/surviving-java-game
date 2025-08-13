package com.company.persons;

import com.company.Main;
import com.company.MainFrame;
import com.company.objects.Marker;
import com.company.objects.Mine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import static com.company.MainFrame.marker;
import static com.company.MainFrame.mine;

public class Person implements KeyListener {
    private Image personImage = new ImageIcon("image/personImage.png").getImage();
    private int x = 200,y = 600;
    private boolean canMoveY = true;
    public Person(){ MainFrame.frame.addKeyListener(this); }
    public Image getPersonImage() { return personImage; }
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isCanMoveY() { return canMoveY; }

    public void setPersonImage(Image personImage) { this.personImage = personImage; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }

    @Override
    public void keyTyped(KeyEvent e) { }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()){
            case KeyEvent.VK_W: if(canMoveY){ y-=20; } break;
            case KeyEvent.VK_A: x-=20; break;
            case KeyEvent.VK_S: y+=20; break;
            case KeyEvent.VK_D: x+=20; break;
            case KeyEvent.VK_E: Marker.gotoJob = true; break;
        }
        if(y - personImage.getHeight(null) < mine.getY() + mine.getMountainImage().getHeight(null) - 300){
            if(mine.getX()+mine.getMountainImage().getWidth(null) > x){
                canMoveY = false;
            }
            else {
                canMoveY = true;
            }
        }
        else {
            canMoveY = true;
        }
        if((x > mine.getX() - personImage.getWidth(null))
        && (x < mine.getX() + mine.getMountainImage().getWidth(null))
        && (y > mine.getY() - personImage.getHeight(null))
        && (y < mine.getY() + mine.getMountainImage().getHeight(null))){
            Mine.isNearMountain = true;
            marker.setX(360);
            marker.setY(300);
            if((x > marker.getX() - personImage.getWidth(null))
                && (x < marker.getX() + marker.getMarkerImage().getWidth(null))
                    &&(y > marker.getY() - personImage.getHeight(null))
                    && (y < marker.getY() + marker.getMarkerImage().getHeight(null))){
                Marker.isOnMarker = true;
            }
            else{
                Marker.isOnMarker =  false;
            }
        }
        else{
            Mine.isNearMountain = false;
        }
        MainFrame.panel.repaint();
    }




    @Override
    public void keyReleased(KeyEvent e) { }
}
