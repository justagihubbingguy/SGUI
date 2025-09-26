package net.javax.screen.sgui;

import jdk.jfr.MemoryAddress;

import javax.swing.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.awt.event.*;
public class Button {

    private JButton button;

    public void createButton(String name) {
        button = new JButton(name);
    }
    public void setBoundR(int x, int y, int width, int height) {
        button.setBounds(x ,y , width, height);
    }
    public void setOnclick(Consumer<JButton> onClick) {
        button.addActionListener(e -> onClick.accept(button));
    }
    public void setIsEnabled(boolean state) {
        button.setEnabled(state);
    }
    public void setMiniBatch(Icon icon) {
        button.setIcon(icon);
    }
    public void setTextX(int x) {
        button.setHorizontalTextPosition(x);
    }
    public void setTextY(int y) {
        button.setVerticalTextPosition(y);
    }
    public int getCompX() {
        return button.getX();
    }
    public int getCompY() {
        return button.getY();
    }
    public int getWidthI() {
        return button.getWidth();
    }
    public int getHeightI() {
        return button.getHeight();
    }
    public float getAX() {
        return button.getAlignmentX();
    }
    public float getAY() {
        return button.getAlignmentY();
    }
    public String getButtonText() {
        return button.getText();
    }
    public Icon getMiniBatch() {
        return button.getIcon();
    }
    public int getTextX() {
        return button.getHorizontalTextPosition();
    }
    public int getTextY() {
        return button.getVerticalTextPosition();
    }
    public JButton getButton() {
        return button;
    }
}
