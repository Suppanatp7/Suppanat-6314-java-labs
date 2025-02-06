package piyayotai.suppanat.lab8;

import javax.swing.*;
import java.awt.*;

public class MobileDeviceV3 extends MobileDeviceV2 {
    private JMenuBar menuBar;

    public MobileDeviceV3(String title) {
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();
        addMenus();
    }

    private void addMenus() {
        menuBar = new JMenuBar();
        
        // File Menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.add(new JMenuItem("New"));
        fileMenu.add(new JMenuItem("Open"));
        fileMenu.add(new JMenuItem("Save"));
        fileMenu.add(new JMenuItem("Exit"));
        
        // Config Menu
        JMenu configMenu = new JMenu("Config");
        
        // Size Submenu
        JMenu sizeMenu = new JMenu("Size");
        sizeMenu.add(new JMenuItem("Small"));
        sizeMenu.add(new JMenuItem("Medium"));
        sizeMenu.add(new JMenuItem("Large"));
        sizeMenu.add(new JMenuItem("Extra Large"));
        
        // Color Submenu
        JMenu colorMenu = new JMenu("Color");
        colorMenu.add(new JMenuItem("Black"));
        colorMenu.add(new JMenuItem("Red"));
        colorMenu.add(new JMenuItem("Green"));
        colorMenu.add(new JMenuItem("Blue"));
        
        // Font Submenu
        JMenu fontMenu = new JMenu("Font");
        fontMenu.add(new JMenuItem("Font 1"));
        fontMenu.add(new JMenuItem("Font 2"));
        fontMenu.add(new JMenuItem("Font 3"));
        
        // Add submenus to Config Menu
        configMenu.add(sizeMenu);
        configMenu.add(colorMenu);
        configMenu.add(fontMenu);
        
        // Add menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(configMenu);
        
        // Set menu bar to frame
        setJMenuBar(menuBar);
    }

    public static void createAndShowGUI() {
        MobileDeviceV3 mdv3 = new MobileDeviceV3("Mobile Device V3");
        mdv3.addComponents();
        mdv3.setFrameFeatures();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }
}
