package org.example;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import org.example.view.GaleriHewanFrame;

// Titik masuk utama untuk menyiapkan Look and Feel sistem lalu menampilkan GaleriHewanFrame
public class Main {

    public static void main(String[] args) {
        // Jalankan UI pada Event Dispatch Thread agar aman dari race condition Swing
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            GaleriHewanFrame frame = new GaleriHewanFrame();
            frame.setVisible(true);
        });
    }
}
