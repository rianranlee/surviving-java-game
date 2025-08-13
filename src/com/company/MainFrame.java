package com.company;

import com.company.objects.Fire;
import com.company.objects.MainHouse;
import com.company.objects.Marker;
import com.company.objects.Mine;
import com.company.persons.Person;

import javax.swing.*;
import java.awt.*;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class MainFrame {
    public static JFrame frame = new JFrame();
    public static JPanel panel;
    private int frameSizeX = 1920,frameSizeY = 1080;
    private Image backGround = new ImageIcon("image/backGround.png").getImage();
    public Person person = new Person();
    public static Mine mine = new Mine();
    public static Marker marker = new Marker();
    public static Fire fire = new Fire();
    public static MainHouse mainHouse = new MainHouse();
    public MainFrame(){
        panel = new JPanel(){
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                g.drawImage(backGround,0,0,null);
                g.drawImage(mine.getMountainImage(),mine.getX(),mine.getY(),null);
                for(int i=0;i<6;i++){
                    fire.setX(1200);
                    g.drawImage(fire.getFireDraw(),fire.getX(),fire.getY(),null);
                    fire.getTimer().start();
                }
                g.drawImage(person.getPersonImage(),person.getX(),person.getY(),null);
                if(mainHouse.getHouseLevel() == 1){
                    g.drawImage(mainHouse.getImage(),mainHouse.getX(),mainHouse.getY(),null);
                }
                if(Mine.isNearMountain){
                    g.drawImage(marker.getMarkerImage(),marker.getX(), marker.getY(), null);
                }
                if(Marker.isOnMarker){
                    g.drawString(marker.getOnMarker(),410,50);
                }
                if(Marker.gotoJob){
                    marker.setOnMarker("Работник отправлен на работу");
                }
               panel.repaint();
            }
        };
        frame.setSize(frameSizeX,frameSizeY);
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.add(panel);
        frame.setVisible(true);
    }
}
