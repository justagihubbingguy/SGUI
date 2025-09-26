package net.javax.screen.sgui;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class Application {
    private JFrame frame;
    public void createScreen(int width, int height, String title, Color color) {
        frame = new JFrame(title);
        frame.setSize(width , height);
        frame.setVisible(true);
        frame.setBackground(color);
        frame.setIconImage(null);
        Border etched = BorderFactory.createEtchedBorder();
        UIManager.put("Button.border", etched);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void add(Component comp) {
        if (frame != null) {
            frame.add(comp);
            frame.repaint();
        }
    }
    public static void main(String[] args) {
        Application app = new Application();
        Button btn = new Button();
        btn.createButton("hiop");
        btn.setBoundR(50,50,100,30);
        app.add(btn.getButton());
        app.createScreen(500,500,"Window",Color.red);
    }
}
