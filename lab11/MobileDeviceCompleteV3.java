package piyayotai.suppanat.lab11;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;

public class MobileDeviceCompleteV3 extends MobileDeviceCompleteV2 implements ComponentListener {

    public MobileDeviceCompleteV3(String title) {
        super(title);
    }

    @Override
    protected void addListeners() {
        super.addListeners();
        this.addComponentListener(this); // Add Component Listener
    }

    @Override
    public void componentResized(ComponentEvent e) {
        int width = this.getWidth();
        int height = this.getHeight();
        JOptionPane.showMessageDialog(this, "Window resized to: " + width + " x " + height, "Message", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void componentMoved(ComponentEvent e) {
        int x = this.getX();
        int y = this.getY();
        JOptionPane.showMessageDialog(this, "Window moved to: X=" + x + " Y=" + y, "Message", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void componentShown(ComponentEvent e) {
        JOptionPane.showMessageDialog(this, "Window is now visible.", "Message", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void componentHidden(ComponentEvent e) {
        JOptionPane.showMessageDialog(this, "Window is now hidden.", "Message", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void createAndShowGUI() {
        MobileDeviceCompleteV3 window = new MobileDeviceCompleteV3("Mobile Device Complete V3");
        window.addComponents();
        window.addMenus();
        window.addListeners(); // Ensure listeners are added
        window.setFrameFeatures();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }
}
