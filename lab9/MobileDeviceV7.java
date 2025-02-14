package piyayotai.suppanat.lab9;

import javax.swing.*;
import java.awt.*;

public class MobileDeviceV7 extends MobileDeviceV6 {

    protected JPanel imagePanel;

    public MobileDeviceV7(String title) {
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();

        // Pre-fill the form with Samsung Galaxy S25 Ultra data
        deviceNameField.setText("Samsung Galaxy S25 Ultra");
        brandField.setText("Samsung");
        priceField.setText("46900");
        typeGroup.clearSelection();
        smartphoneButton.setSelected(true);  // Default selection for Smartphone
        osComboBox.setSelectedItem("Android");  // Pre-select Android

        // Fill features text area
        String features = "200MP Camera\n1TB Storage\nSnapdragon Gen 4 Processor\n5000mAh Battery\n" +
                          "6.8-inch AMOLED Display\n120Hz Refresh Rate\nFast Charging";
        featuresTextArea.setText(features);

        // Pre-select vendor
        vendorList.setSelectedValue("AIS", true); 

        // Set device rating to 9
        ratingSlider.setValue(9); 

        // Add Samsung Galaxy S25 Ultra image using ReadImage class
        ReadImage image = new ReadImage("picture/S25-ultra.jpg");
        image.setPreferredSize(new Dimension(400, 400));
        imagePanel = new JPanel(new GridLayout(0,1)); 
        imagePanel.add(image);
        mainPanel.add(imagePanel, BorderLayout.CENTER);

    }

    public static void createAndShowGUI() {
        MobileDeviceV7 mdv7 = new MobileDeviceV7("Mobile Device V7");
        mdv7.addComponents();
        mdv7.setFrameFeatures();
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
