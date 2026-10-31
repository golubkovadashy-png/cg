package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {
    @Override
    public void paint(Graphics gr) {
        Graphics2D g =(Graphics2D)gr;
        super.paint(g);
        drawSun(g, getWidth() /2, getWidth() /2, 50,100,33, Color.ORANGE);
        /*g.setPaint( new LinearGradientPaint(
                0,0,500,500,
                new float[] {0.1f , 0.5f, 0.9f},
                new Color [] {Color.RED, Color.BLUE, Color.PINK}
        ));
        g.drawLine(50,100,150,70);
        g.drawLine(150,70,250,100);
        //g.setColor(Color.PINK);
        g.drawRect(50,100,200, 100);
        Font f = new Font("Times New Roman", Font.PLAIN, 40 );
        g.drawOval(125, 85, 50, 10);
        //g.setColor(Color.GRAY);
        g.setFont(f);
        g.fillRect(500,200,40,40); //закрашенный

        g.drawString("AAAAAAAAA", 50,50);
*/
    }
    public static void drawSun(Graphics2D g, int x, int y, int r, int l, int n, Color c){
        g.setColor(c);
        g.fillOval(x-r,y-r,r+r,r+r);
        double da = Math.PI * 2 /n;
        for ( int i = 0; i < n; i++){
            double a= da*i;
            double x1 = Math.cos(a) * r+x;
            double y1 = Math.sin(a)*r+y;
            double x2 = Math.cos(a) * (r+l)+x;
            double y2 = Math.sin(a)*(r+l) +y;
            g.drawLine( (int)x1, (int)y1, (int)x2, (int)y2);


        }
    }
}
