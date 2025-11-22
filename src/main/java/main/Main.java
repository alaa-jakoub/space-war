package main;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class Main {
    public static JFrame frame=new JFrame();

    public static void main(String args[]) throws IOException {
        GamePanel gp=new GamePanel();
        frame.setTitle("SPACE FIGHT_ALAA JB");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(gp);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(false);
        gp.startGameThread();


    }

}
