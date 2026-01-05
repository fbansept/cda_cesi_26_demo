package edu.fbansept.democda26.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Fenetre extends JFrame {

    public Fenetre() {
        this.setSize(500, 500);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        JButton bouton = new JButton("Clic moi");

        //Javascript : bouton.addEventListener("click" , () => console.log("cliqué !"))

//        ActionListener evenement = new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                System.out.println("Tu m'as cliqué");
//            }
//        };
        //Javascript : bouton.addEventListener("click" , () => console.log("cliqué !"))
        bouton.addActionListener(e -> System.out.println("Tu m'as cliqué"));

        panel.add(bouton);

        this.getContentPane().add(panel);

        this.setVisible(true);
    }

    public static void main(String[] args) {
        new Fenetre();
    }

}
