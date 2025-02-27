package piyayotai.suppanat.lab11;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MobileDeviceCompleteV4 extends MobileDeviceCompleteV2 implements ActionListener {

    private JMenu colorMenu;
    private JMenuItem customColorMI;

    public MobileDeviceCompleteV4(String title) {
        super(title);
    }

    @Override
    protected void addMenus() {
        super.addMenus();

        // Create "Config" menu
        if (configMenu == null) {
            configMenu = new JMenu("Config");
            menuBar.add(configMenu);
        }

        // Create "Color" menu inside "Config"
        colorMenu = new JMenu("Color");
        configMenu.add(colorMenu);

        // Create "Custom" menu item
        customColorMI = new JMenuItem("Custom");
        colorMenu.add(customColorMI);

        // Add action listener to Custom color menu item
        customColorMI.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == customColorMI) {
            // Show JColorChooser dialog
            Color selectedColor = JColorChooser.showDialog(this, "Choose Text Color", deviceNameField.getForeground());

            // If the user selects a color (not null), apply it to all text fields
            if (selectedColor != null) {
                deviceNameField.setForeground(selectedColor);
                brandField.setForeground(selectedColor);
                priceField.setForeground(selectedColor);
            }
        }
    }

    public static void createAndShowGUI() {
        MobileDeviceCompleteV4 window = new MobileDeviceCompleteV4("Mobile Device Complete V4");
        window.addComponents();
        window.addMenus();
        window.addListeners();
        window.setFrameFeatures();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MobileDeviceCompleteV4::createAndShowGUI);
    }
}
