/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import View.FormSiswa;

/**
 *
 * @author ridwan
 */
public class Main {
    
    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(new Runnable() {

            @Override
            public void run() {

                new FormSiswa().setVisible(true);

            }

        });

    }
    
}
