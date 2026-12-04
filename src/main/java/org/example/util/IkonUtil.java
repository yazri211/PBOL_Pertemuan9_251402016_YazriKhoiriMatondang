package org.example.util;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

// Utilitas untuk menggambar ikon jejak kaki aplikasi secara programatik
public class IkonUtil {

    private IkonUtil() {
    }

    public static BufferedImage buatIkonAplikasi() {
        BufferedImage ikon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = ikon.createGraphics();
        // Aktifkan anti-aliasing agar tepi bentuk oval pada ikon tidak bergerigi
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(45, 110, 200));

        // Menggambar bantalan telapak kaki utama dan empat jari di atasnya
        g.fillOval(8, 14, 16, 13);
        g.fillOval(4, 8, 6, 7);
        g.fillOval(10, 4, 6, 7);
        g.fillOval(17, 4, 6, 7);
        g.fillOval(22, 8, 6, 7);

        g.dispose();
        return ikon;
    }
}
