package piyayotai.suppanat.lab11;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import piyayotai.suppanat.lab9.ReadImage;

public class MobileDeviceCompleteV2 extends MobileDeviceComplete implements ActionListener {

    public MobileDeviceCompleteV2(String title) {
        super(title);
    }

    protected void addListeners() {
        deviceNameField.addActionListener(this);
        brandField.addActionListener(this);
        priceField.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == deviceNameField) {
            JOptionPane.showMessageDialog(this, "You pressed Enter in Device Name field: " + deviceNameField.getText(),
                    "Notification", JOptionPane.INFORMATION_MESSAGE);
        } else if (src == brandField) {
            JOptionPane.showMessageDialog(this, "Brand field says: " + brandField.getText(),
                    "Notification", JOptionPane.INFORMATION_MESSAGE);
        } else if (src == priceField) {
            JOptionPane.showMessageDialog(this, "Price entered: " + priceField.getText(),
                    "Notification", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    @Override
    protected void addComponents() {
        super.addComponents();

        // Load the image using ReadImage
        imagePanel = new ReadImage("picture/S25-ultra.jpg");
        imagePanel.setPreferredSize(new java.awt.Dimension(600, 450));

        bottomPanel.add(imagePanel, java.awt.BorderLayout.NORTH);
    }

    public static void createAndShowGUI() {
        MobileDeviceCompleteV2 mdc2 = new MobileDeviceCompleteV2("Mobile Device Complete V2");
        mdc2.addComponents();
        mdc2.addMenus();
        mdc2.addListeners();
        mdc2.setFrameFeatures();
    }

    public static void main(String[] args) {
        // This runs on the main thread
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // This runs on the EDT
                createAndShowGUI();
            }
        });
    }
}
