package piyayotai.suppanat.lab9;

import javax.swing.*;
import java.awt.*;

public class MobileDeviceV6 extends MobileDeviceV5 {

    public MobileDeviceV6(String title) {
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();

        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Color labelColor = new Color(0x000080); // Dark Blue
        Font textAreaFont = new Font("Arial", Font.ITALIC, 14);

        Color textFieldFg = Color.LIGHT_GRAY;
        deviceNameField.setForeground(Color.DARK_GRAY);
        brandField.setForeground(Color.DARK_GRAY);
        priceField.setForeground(Color.DARK_GRAY);

        deviceNameField.setBackground(textFieldFg);
        brandField.setBackground(textFieldFg);
        priceField.setBackground(textFieldFg);

        typeLabel.setFont(labelFont);
        priceLabel.setFont(labelFont);
        brandLabel.setFont(labelFont);
        deviceNameLabel.setFont(labelFont);
        ratingPanelLabel.setFont(labelFont);
        vendorPanelLabel.setFont(labelFont);
        featuresLabel.setFont(labelFont);
        osLabel.setFont(labelFont);

        typeLabel.setForeground(labelColor);
        priceLabel.setForeground(labelColor);
        brandLabel.setForeground(labelColor);
        deviceNameLabel.setForeground(labelColor);
        ratingPanelLabel.setForeground(labelColor);
        vendorPanelLabel.setForeground(labelColor);
        featuresLabel.setForeground(labelColor);
        osLabel.setForeground(labelColor);


        if (featuresTextArea != null) {
            featuresTextArea.setBackground(new Color(255, 255, 204)); // Light Yellow
            featuresTextArea.setForeground(textFieldFg);
            featuresTextArea.setFont(textAreaFont);
            featuresTextArea.setForeground(Color.BLACK);
            featuresTextArea.setLineWrap(true);
            featuresTextArea.setWrapStyleWord(true);
        }

        // Customize Vendor List Appearance
        if (vendorList != null) {
            vendorList.setBackground(Color.LIGHT_GRAY);
            vendorList.setForeground(new Color(0x006400)); // Dark Green
            vendorList.setFont(new Font("Arial", Font.BOLD, 14));
            vendorList.setSelectionBackground(Color.YELLOW);
            vendorList.setSelectionForeground(Color.BLACK);
        }

        // Customize Buttons
        if (okButton != null) {
            okButton.setForeground(Color.GREEN);
            okButton.setBackground(Color.WHITE);
        }

        if (cancelButton != null) {
            cancelButton.setForeground(Color.RED);
            cancelButton.setBackground(Color.WHITE);
        }
    }

    public static void createAndShowGUI() {
        MobileDeviceV6 mdv6 = new MobileDeviceV6("Mobile Device V6");
        mdv6.addComponents();
        mdv6.setFrameFeatures();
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
