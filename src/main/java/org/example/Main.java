package org.example;

// Mengimpor kelas AWT untuk pengaturan layout, warna, dan ikon jendela
import java.awt.BorderLayout;
// Mengimpor kelas Color untuk pewarnaan komponen antarmuka
import java.awt.Color;
// Mengimpor kelas Graphics2D untuk menggambar ikon jendela secara programatik
import java.awt.Graphics2D;
// Mengimpor kelas RenderingHints agar gambar ikon terlihat halus
import java.awt.RenderingHints;
// Mengimpor BufferedImage untuk menampung piksel ikon aplikasi
import java.awt.image.BufferedImage;
// Mengimpor JFrame sebagai kelas induk jendela utama aplikasi
import javax.swing.JFrame;
// Mengimpor SwingUtilities agar UI dijalankan pada Event Dispatch Thread
import javax.swing.SwingUtilities;
// Mengimpor UIManager untuk menerapkan tampilan bawaan sistem operasi
import javax.swing.UIManager;

// Kelas utama mewarisi JFrame agar berperan langsung sebagai jendela aplikasi Galeri Hewan
public class Main extends JFrame {

    // Konstruktor menginisialisasi seluruh properti dasar jendela saat objek dibuat
    public Main() {
        // Memanggil method pengaturan frame agar kode konstruktor tetap terstruktur
        aturFrame();
    }

    // Method ini mengatur judul, ukuran, posisi, layout, dan ikon jendela utama
    private void aturFrame() {
        // Menetapkan judul jendela sesuai ketentuan aplikasi
        setTitle("Galeri Hewan");
        // Mengatur ukuran jendela menjadi 750 x 480 piksel agar proporsional
        setSize(750, 480);
        // Menempatkan jendela di tengah layar saat program pertama kali dijalankan
        setLocationRelativeTo(null);
        // Mencegah jendela langsung tertutup saat tombol X ditekan agar konfirmasi keluar bisa dijalankan
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        // Menggunakan BorderLayout dengan jarak 10 piksel antarkomponen utama
        setLayout(new BorderLayout(10, 10));
        // Mengatur latar belakang panel konten menjadi putih agar serasi dengan area galeri
        getContentPane().setBackground(Color.WHITE);
        // Memasang ikon jejak kaki buatan pada title bar sebagai improvisasi tampilan
        setIconImage(buatIkonAplikasi());
    }

    // Method improvisasi untuk menggambar ikon jejak kaki hewan berukuran 32x32 piksel
    private BufferedImage buatIkonAplikasi() {
        // Membuat kanvas gambar transparan berukuran 32x32 piksel
        BufferedImage ikon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        // Mengambil objek grafis 2D untuk menggambar bentuk ikon
        Graphics2D g = ikon.createGraphics();
        // Mengaktifkan anti-aliasing agar tepi lingkaran ikon tidak bergerigi
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Memilih warna biru lembut agar selaras dengan tema sorotan aplikasi
        g.setColor(new Color(45, 110, 200));
        // Menggambar bantalan utama telapak kaki hewan di bagian tengah bawah
        g.fillOval(8, 14, 16, 13);
        // Menggambar jari kaki kiri luar
        g.fillOval(4, 8, 6, 7);
        // Menggambar jari kaki kiri tengah
        g.fillOval(10, 4, 6, 7);
        // Menggambar jari kaki kanan tengah
        g.fillOval(17, 4, 6, 7);
        // Menggambar jari kaki kanan luar
        g.fillOval(22, 8, 6, 7);
        // Melepaskan resource grafis setelah selesai menggambar
        g.dispose();
        // Mengembalikan gambar ikon yang sudah jadi ke pemanggil
        return ikon;
    }

    // Titik masuk utama program untuk menyiapkan Look and Feel lalu menampilkan jendela
    public static void main(String[] args) {
        // Menjalankan blok UI di Event Dispatch Thread agar thread-safe
        SwingUtilities.invokeLater(() -> {
            // Mencoba menerapkan Look and Feel bawaan sistem operasi
            try {
                // Mengambil nama kelas Look and Feel sistem operasi yang sedang aktif
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            // Menangkap pengecualian jika sistem gagal memuat Look and Feel bawaan
            } catch (Exception e) {
                // Menampilkan detail error ke konsol tanpa menghentikan aplikasi
                e.printStackTrace();
            }
            // Membuat instance jendela utama Galeri Hewan
            Main frame = new Main();
            // Menampilkan jendela ke layar pengguna
            frame.setVisible(true);
        });
    }
}
