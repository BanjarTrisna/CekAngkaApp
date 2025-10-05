package com.aplikasi;

import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        // Jalankan GUI di Event Dispatch Thread (praktik terbaik di Swing)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                CekAngkaFrame frame = new CekAngkaFrame();
                frame.setTitle("Aplikasi Cek Nomor Ganjil/Genap & Prima");
                frame.setLocationRelativeTo(null); // Posisikan di tengah layar
                frame.setVisible(true);
            }
        });
    }
}