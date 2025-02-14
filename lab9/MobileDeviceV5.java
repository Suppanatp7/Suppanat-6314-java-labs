package piyayotai.suppanat.lab9;

import javax.swing.*;
import java.awt.*;

public class MobileDeviceV5 extends MobileDeviceV4 {

    protected JList<String> vendorList;
    protected JSlider ratingSlider;
    protected JLabel vendorPanelLabel,ratingPanelLabel;

    public MobileDeviceV5(String title) {
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();

        // Add Vendor Selection JList
        vendorPanelLabel = new JLabel( "The device is available at:");
        String[] vendors = {"AIS", "True", "DTAC", "Shopee"};
        vendorList = new JList<>(vendors);
        vendorList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        vendorList.setSelectedValue("AIS", true); // Default selection
        JScrollPane vendorScrollPane = new JScrollPane(vendorList);
        vendorScrollPane.setPreferredSize(new Dimension(200, 80));

        // Vendor selection panel

        

        // Add Rating Slider
         ratingPanelLabel = new JLabel("Rate the device (0-10):");
        ratingSlider = new JSlider(0, 10, 5); // Rating range from 0 to 10, default is 5
        ratingSlider.setMajorTickSpacing(1);
        ratingSlider.setPaintTicks(true);
        ratingSlider.setPaintLabels(true);

        // Rating panel


        formPanel.add(vendorPanelLabel);
        formPanel.add(vendorScrollPane);
        formPanel.add(ratingPanelLabel);
        formPanel.add(ratingSlider);
    }

    public static void createAndShowGUI() {
        MobileDeviceV5 mdv5 = new MobileDeviceV5("Mobile Device V5");
        mdv5.addComponents();
        mdv5.setFrameFeatures();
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
