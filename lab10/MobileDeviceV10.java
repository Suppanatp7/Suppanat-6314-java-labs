package piyayotai.suppanat.lab10;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MobileDeviceV10 extends MobileDeviceV9 implements ActionListener, ListSelectionListener, ChangeListener {

    public MobileDeviceV10(String title) {
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();

        osComboBox.addActionListener(this);        
        vendorList.addListSelectionListener(this); 
        ratingSlider.addChangeListener(this); 
    }

    //OS Change
    @Override
    public void actionPerformed(ActionEvent e) {
        super.actionPerformed(e);
        if (e.getSource() == osComboBox) {
            String selectedOS = (String) osComboBox.getSelectedItem();
            JOptionPane.showMessageDialog(this, "Selected OS: " + selectedOS, "OS Changed", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    //Vendor change
    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) { // Prevent multiple triggers
            java.util.List<String> selectedVendors = vendorList.getSelectedValuesList();
            String message = selectedVendors.isEmpty() ? "No Vendor Selected" : "Selected Vendors: " + String.join(", ", selectedVendors);
            JOptionPane.showMessageDialog(this, message, "Vendor Selection Changed", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    //Rating Change
    @Override
    public void stateChanged(ChangeEvent e) {
        if (!ratingSlider.getValueIsAdjusting()){
        int rating = ratingSlider.getValue();
        JOptionPane.showMessageDialog(this, "New Rating: " + rating, "Rating Changed", JOptionPane.INFORMATION_MESSAGE);
    } }


    public static void createAndShowGUI() {
        MobileDeviceV10 mdv10 = new MobileDeviceV10("Mobile Device V10");
        mdv10.addComponents();
        mdv10.setFrameFeatures();
        mdv10.addMenus();
        mdv10.addListeners();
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
