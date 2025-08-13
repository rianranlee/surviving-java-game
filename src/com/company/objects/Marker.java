package com.company.objects;

import javax.swing.*;
import java.awt.*;

public class Marker {
    private  Image markerImage = new ImageIcon("image/marker.png").getImage();
    private int x,y;
    public static boolean isOnMarker = false;
    String onMarker = new String("Чтобы отправить работника на работу, нажмите E");
    public static boolean gotoJob = false;
    public Image getMarkerImage() {
        return markerImage;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setMarkerImage(Image markerImage) {
        this.markerImage = markerImage;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isOnMarker() {
        return isOnMarker;
    }

    public String getOnMarker() {
        return onMarker;
    }

    public void setOnMarker(boolean onMarker) {
        isOnMarker = onMarker;
    }

    public void setOnMarker(String onMarker) {
        this.onMarker = onMarker;
    }
}
