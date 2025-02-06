package piyayotai.suppanat.lab8;

import javax.swing.*;
import java.awt.*;

public class MySimpleWindow extends JFrame{
    protected JButton resetButton, submitButton;
    protected JPanel mainPanel, buttonPanel ;

    public MySimpleWindow(String title){
        super(title);

    }

    protected void addComponents(){
        resetButton = new JButton("Cancel");
        submitButton = new JButton("OK");


        mainPanel = new JPanel();
        buttonPanel = new JPanel();

        buttonPanel.add(resetButton);
        buttonPanel.add(submitButton);

        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);


    }

    protected void setFrameFeatures(){
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
    }

    public static void createAndShowGUI(){
        MySimpleWindow msw = new MySimpleWindow("My Simple Window");
        msw.addComponents();
        msw.setFrameFeatures();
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