package piyayotai.suppanat.lab10;
import piyayotai.suppanat.lab9.MobileDeviceV7;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.ProtectionDomain;
import java.util.List;



public class MobileDeviceV8 extends MobileDeviceV7 implements ActionListener {

    public MobileDeviceV8(String title) {
        super(title);
    }

    @Override
    protected void addComponents(){
        super.addComponents();
    }

    @Override
    protected void addMenus(){
        super.addMenus();
    }

    protected void addListeners(){
        okButton.addActionListener(this);
        cancelButton.addActionListener(this);

    }

    protected void onOKButton(){
        String Message = "Device Name:" + deviceNameField.getText() + "\nBrand:" + brandField.getText() + "\nPrice:"+ priceField.getText()+ "\nType:" + checkType() + "\nOperating System:" + osComboBox.getSelectedItem()+ "\nFeature:" + featuresTextArea.getText()+ "\nAvailable at:"+ getList() + "\nRating:" + ratingSlider.getValue() ;
        JOptionPane.showMessageDialog(this, Message,"Device Information", JOptionPane.INFORMATION_MESSAGE );
    }

    String checkType(){
        if (smartphoneButton.isSelected() == true){
            return smartphoneButton.getText();
        } else{
            return tabletButton.getText();
        }
    }
    private String getList() {
        List<String> selectedVendors = vendorList.getSelectedValuesList();
        return selectedVendors.isEmpty() ? "None" : String.join(", ", selectedVendors);
    }
    

    protected void onCancelButton(){
        deviceNameField.setText("");
        brandField.setText("");
        priceField.setText("");
        osComboBox.setSelectedIndex(0);
        featuresTextArea.setText("");
        ratingSlider.setValue(5);
        vendorList.clearSelection();
        typeGroup.clearSelection();
    }


    @Override
    public void actionPerformed(ActionEvent e){
        Object src = e.getSource();
        if (src == okButton){
            onOKButton();
        } else if (src == cancelButton){
            onCancelButton();
        }

    }

    public static void createAndShowGUI(){
        MobileDeviceV8 mdv8 = new MobileDeviceV8("Mobile Device V8");
        mdv8.addComponents();
        mdv8.setFrameFeatures();
        mdv8.addListeners();
        mdv8.addMenus();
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