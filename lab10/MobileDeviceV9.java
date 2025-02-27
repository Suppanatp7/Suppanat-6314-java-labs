package piyayotai.suppanat.lab10;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class MobileDeviceV9 extends MobileDeviceV8 implements ActionListener {

    public MobileDeviceV9(String title) {
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();
    }


    @Override
    protected void addMenus() {
        super.addMenus();

        // Add action listeners to menu items
        for (int i = 0; i < fileMenu.getItemCount(); i++) {
            fileMenu.getItem(i).addActionListener(this);
        }
        for (int i = 0; i < sizeMenu.getItemCount(); i++) {
            sizeMenu.getItem(i).addActionListener(this);
        }
        for (int i = 0; i < colorMenu.getItemCount(); i++) {
            colorMenu.getItem(i).addActionListener(this);
        }
        for (int i = 0; i < fontMenu.getItemCount(); i++) {
            fontMenu.getItem(i).addActionListener(this);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        super.actionPerformed(e);
        Object src = e.getSource();
        String command = e.getActionCommand();

        // Handle File Menu Actions
        switch (command) {
            case "New":
                onCancelButton();
                break;
            case "Open":
                openFile();
                break;
            case "Save":
                saveFile();
                break;
            case "Exit":
                System.exit(0);
                break;
            case "Small":
                changeFontSize(10);
                break;
            case "Medium":
                changeFontSize(14);
                break;
            case "Large":
                changeFontSize(18);
                break;
            case "Extra Large":
                changeFontSize(22);
                break;
            case "Black":
                changeTextColor(Color.BLACK);
                break;
            case "Red":
                changeTextColor(Color.RED);
                break;
            case "Green":
                changeTextColor(Color.GREEN);
                break;
            case "Blue":
                changeTextColor(Color.BLUE);
                break;
            case "font1":
                changeFontStyle("Serif");
                break;
            case "font2":
                changeFontStyle("SansSerif");
                break;
            case "font3":
                changeFontStyle("Monospaced");
                break;
        }
    }

    // Method to handle opening a file
    private void openFile() {
        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showOpenDialog(this);

        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            JOptionPane.showMessageDialog(this, "Opened file: " + selectedFile.getName(), "File Opened", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Method to handle saving a file
    private void saveFile() {
        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showSaveDialog(this);

        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            JOptionPane.showMessageDialog(this, "Saved file: " + selectedFile.getName(), "File Saved", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Method to change font size of text fields and text area
    protected  void changeFontSize(int size) {
        Font newSize = new Font("Arial", Font.PLAIN, size);
        deviceNameField.setFont(newSize);
        brandField.setFont(newSize);
        priceField.setFont(newSize);
        featuresTextArea.setFont(newSize);
    }

    // Method to change text color of text fields and text area
    protected void changeTextColor(Color color) {
        deviceNameField.setForeground(color);
        brandField.setForeground(color);
        priceField.setForeground(color);
        featuresTextArea.setForeground(color);
    }

    // Method to change font style of text fields and text area
    protected void changeFontStyle(String fontName) {
        Font currentFont = deviceNameField.getFont();
        Font newFont = new Font(fontName, Font.PLAIN, currentFont.getSize());
        deviceNameField.setFont(newFont);
        brandField.setFont(newFont);
        priceField.setFont(newFont);
        featuresTextArea.setFont(newFont);
    }
    


    public static void createAndShowGUI() {
        MobileDeviceV9 mdv9 = new MobileDeviceV9("Mobile Device V9");
        mdv9.addComponents();
        mdv9.setFrameFeatures();
        mdv9.addMenus();
        mdv9.addListeners();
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