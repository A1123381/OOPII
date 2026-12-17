package House;

import javax.swing.*;
import java.awt.*;

public class House extends JPanel{
    public House(){
        setPreferredSize(new Dimension(500,400));
    }
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        drawSkyAndGrass(g);
        drawSun(g,430,70,30);
        drawCloud(g,50,35);
        drawHouse(g, 150, 180, 200, 150); 
        drawRoof(g, 130, 370, 180, 90);   
        drawDoor(g, 225, 250, 50, 80);
        drawWindow(g, 170, 210, 45, 45);   
        drawWindow(g, 285, 210, 45, 45);  
        drawSignature(g, "A1123381 蔡子翔", 380, 385);

    }

    private void drawSkyAndGrass(Graphics g){
        g.setColor(new Color(135,206,235));
        g.fillRect(0,0,500,200);
        g.setColor(new Color(60,179,75));
        g.fillRect(0,200,500,200);
    }
   
    private void drawSun(Graphics g,int cx,int cy,int r){
        g.setColor(Color.YELLOW);
        g.fillOval(cx-r, cy-r, r*2 , r*2);
        for(int i=0;i<12;i++){
            double angle=Math.toRadians(i*30);
            int x1=(int)(cx+(r+5)*Math.cos(angle));
            int y1=(int)(cy+(r+5)*Math.sin(angle));
            int x2=(int)(cx+(r+25)*Math.cos(angle));
            int y2=(int)(cy+(r+25)*Math.sin(angle));
            g.drawLine(x1,y1,x2,y2);
        }
    }

    private void drawCloud(Graphics g,int x,int y){
        g.setColor(Color.WHITE);
        g.fillOval(x,y+15,70,40);
        g.fillOval(x+35,y,80,55);
        g.fillOval(x+85,y+15,70,40);
    }

    private void drawHouse(Graphics g,int x,int y,int w,int h) {
        g.setColor(Color.RED);
        g.fillRect(x, y, w, h);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, w, h);
    }

    private void drawRoof(Graphics g,int l,int r,int baseY,int topY){
        int topX=((l+r)/2);
        g.setColor(Color.RED);
        g.drawLine(l,baseY,topX,topY);
        g.drawLine(topX,topY,r,baseY);
        g.drawLine(l,baseY,r,baseY);
    }

    private void drawDoor(Graphics g,int x,int y,int w,int h){
        g.setColor(Color.gray);
        g.fillRoundRect(x,y,w,h,15,15);
        g.setColor(Color.YELLOW);
        g.fillOval(x+w-13,y+h/2-2,8,8);
    }
    private void drawWindow(Graphics g,int x,int y,int w,int h){
        g.setColor(Color.BLUE);
        g.fillRect(x, y, w, h);
        g.setColor(Color.BLACK);
        g.drawRect(x,y,w,h);
        g.drawLine(x+w/2,y,x+w/2,y+h);
        g.drawLine(x,y+h/2,x+w,y+h/2);
    }
    private void drawSignature(Graphics g,String text,int x,int y){
        g.setColor(Color.BLACK);
        g.setFont(new Font("Dialog",Font.BOLD,14));
        g.drawString(text,x,y);    
    }
    public static void main(String[] args){
        JFrame frame=new JFrame("我的小房子");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new House());
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}