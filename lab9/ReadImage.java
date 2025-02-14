package piyayotai.suppanat.lab9;

import java.awt.*;
import java.net.URL;
import javax.swing.*;

public class ReadImage extends JPanel {
    private Image image;

    public ReadImage(String imagePath) {
        try {
            // Load the image from resources
            URL imageUrl = getClass().getClassLoader().getResource(imagePath);
            if (imageUrl != null) {
                image = Toolkit.getDefaultToolkit().getImage(imageUrl);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);  // Draw the image within the panel
        }
    }
}
