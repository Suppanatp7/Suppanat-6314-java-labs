package piyayotai.suppanat.lab11;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import piyayotai.suppanat.lab10.MobileDeviceV10;;

public class MobileDeviceV11 extends MobileDeviceV10 implements ActionListener {

    public MobileDeviceV11(String title) {
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();
        smartphoneButton.addActionListener(this);
        tabletButton.addActionListener(this);
    }

    @Override
    protected void addMenus() {
        super.addMenus();
        setMenuAccelerator(menu1, KeyEvent.VK_N);
        setMenuAccelerator(menu2, KeyEvent.VK_O);
        setMenuAccelerator(menu3, KeyEvent.VK_S);
        setMenuAccelerator(menu4, KeyEvent.VK_Q);
    }


    private void setMenuAccelerator(JMenuItem menuItem, int keyEvent) {
        menuItem.setMnemonic(keyEvent); 
        menuItem.setAccelerator(KeyStroke.getKeyStroke(keyEvent, KeyEvent.CTRL_DOWN_MASK));
        menuItem.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        super.actionPerformed(e);
        Object src = e.getSource();

        if (src == smartphoneButton) {
            JOptionPane.showMessageDialog(this, "Smartphone is selected", "Selection Changed", JOptionPane.INFORMATION_MESSAGE);
        } else if (src == tabletButton) {
            JOptionPane.showMessageDialog(this, "Tablet is selected", "Selection Changed", JOptionPane.INFORMATION_MESSAGE);
        }

        if (src == menu1) {
            onCancelButton();
        } else if (src == menu2) {
            JOptionPane.showMessageDialog(this, "Open action triggered", "Open File", JOptionPane.INFORMATION_MESSAGE);
        } else if (src == menu3) {
            JOptionPane.showMessageDialog(this, "Save action triggered", "Save File", JOptionPane.INFORMATION_MESSAGE);
        } else if (src == menu4) {
            System.exit(0);
        }
    }

    public static void createAndShowGUI() {
        MobileDeviceV11 mdv11 = new MobileDeviceV11("Mobile Device V11");
        mdv11.addComponents();
        mdv11.setFrameFeatures();
        mdv11.addMenus();
        mdv11.addListeners();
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
