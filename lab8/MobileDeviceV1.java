package piyayotai.suppanat.lab8;

import javax.swing.*;
import java.awt.*;

public class MobileDeviceV1 extends MySimpleWindow {
    private JTextField deviceNameField, brandField, priceField;
    private JRadioButton smartphoneButton, tabletButton;

    public MobileDeviceV1(String title) {
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();
        
        // Creating labels and text fields
        JLabel deviceNameLabel = new JLabel("Device Name:");
        deviceNameField = new JTextField(15);
        
        JLabel brandLabel = new JLabel("Brand:");
        brandField = new JTextField(15);
        
        JLabel priceLabel = new JLabel("Price:");
        priceField = new JTextField(15);
        
        JLabel typeLabel = new JLabel("Type:");
        smartphoneButton = new JRadioButton("Smartphone", true);
        tabletButton = new JRadioButton("Tablet");
        
        // Grouping radio buttons
        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(smartphoneButton);
        typeGroup.add(tabletButton);
        
        // Creating panels
        JPanel formPanel = new JPanel(new GridLayout(4, 2));
        formPanel.add(deviceNameLabel);
        formPanel.add(deviceNameField);
        formPanel.add(brandLabel);
        formPanel.add(brandField);
        formPanel.add(priceLabel);
        formPanel.add(priceField);
        
        JPanel typePanel = new JPanel();
        typePanel.add(smartphoneButton);
        typePanel.add(tabletButton);
        
        formPanel.add(typeLabel);
        formPanel.add(typePanel);
        
        // Add formPanel to mainPanel
        mainPanel.add(formPanel, BorderLayout.NORTH);
    }

    public static void createAndShowGUI() {
        MobileDeviceV1 mdv1 = new MobileDeviceV1("Mobile Device V1");
        mdv1.addComponents();
        mdv1.setFrameFeatures();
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
