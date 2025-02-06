package piyayotai.suppanat.lab8;

import javax.swing.*;
import java.awt.*;

public class MobileDeviceV2 extends MobileDeviceV1 {
    private JComboBox<String> osComboBox;
    private JTextArea featuresTextArea;

    public MobileDeviceV2(String title) {
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();
        
        // Creating labels and additional components
        JLabel osLabel = new JLabel("Operating System:");
        String[] osOptions = {"Android", "iOS", "Windows", "Others"};
        osComboBox = new JComboBox<>(osOptions);
        osComboBox.setSelectedIndex(0); // Default to Android
        
        JLabel featuresLabel = new JLabel("Features:");
        featuresTextArea = new JTextArea(3, 25);
        JScrollPane scrollPane = new JScrollPane(featuresTextArea);
        
        // Creating extraPanel
        JPanel extraPanel = new JPanel(new GridLayout(2, 2));
        extraPanel.add(osLabel);
        extraPanel.add(osComboBox);
        extraPanel.add(featuresLabel);
        extraPanel.add(scrollPane);
        
        // Add extraPanel to mainPanel
        mainPanel.add(extraPanel, BorderLayout.CENTER);
    }

    public static void createAndShowGUI() {
        MobileDeviceV2 mdv2 = new MobileDeviceV2("Mobile Device V2");
        mdv2.addComponents();
        mdv2.setFrameFeatures();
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
