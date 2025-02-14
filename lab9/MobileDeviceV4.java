package piyayotai.suppanat.lab9;

import piyayotai.suppanat.lab8.MobileDeviceV3;
import javax.swing.*;
import java.awt.*;

public class MobileDeviceV4 extends MobileDeviceV3{
    public MobileDeviceV4(String title){
        super(title);
    }

    @Override
    protected void addComponents() {
        super.addComponents();
        addMenus();
    }


    @Override
    protected void addMenus(){
        super.addMenus();
        menu1.setIcon(new ImageIcon(getClass().getClassLoader().getResource("picture/new_icon.png")));
        menu2.setIcon(new ImageIcon(getClass().getClassLoader().getResource("picture/open_icon.png")));
        menu3.setIcon(new ImageIcon(getClass().getClassLoader().getResource("picture/save_icon.png")));
        menu4.setIcon(new ImageIcon(getClass().getClassLoader().getResource("picture/exit_icon.png")));

        color1.setForeground(Color.BLACK);
        color2.setForeground(Color.RED);
        color3.setForeground(Color.GREEN);
        color4.setForeground(Color.BLUE);

        sizeSmall.setFont(new Font("Arial", Font.PLAIN, 10));
        sizeMedium.setFont(new Font("Arial", Font.PLAIN, 14));
        sizeLarge.setFont(new Font("Arial", Font.PLAIN, 18));
        sizeExtraLarge.setFont(new Font("Arial", Font.PLAIN, 22));

        font1.setFont(new Font("Serif", Font.PLAIN, 14));
        font1.setFont(new Font("SansSerif", Font.PLAIN, 14));
        font1.setFont(new Font("Monospaced", Font.PLAIN, 14));

    }



    public static void createAndShowGUI(){
        MobileDeviceV4 mdv4 = new MobileDeviceV4("Mobile Device V4");
        mdv4.addComponents();
        mdv4.setFrameFeatures();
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
