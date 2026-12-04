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
// Mengimpor kelas KeyEvent untuk mendefinisikan shortcut tombol keyboard pada menu
import java.awt.event.KeyEvent;
// Mengimpor JFrame sebagai kelas induk jendela utama aplikasi
import javax.swing.JFrame;
// Mengimpor JMenu untuk membuat menu File dan Bantuan pada menu bar
import javax.swing.JMenu;
// Mengimpor JMenuBar sebagai wadah menu utama di bagian atas jendela
import javax.swing.JMenuBar;
// Mengimpor JMenuItem untuk membuat pilihan aksi di dalam menu
import javax.swing.JMenuItem;
// Mengimpor JOptionPane untuk menampilkan dialog pesan dan konfirmasi
import javax.swing.JOptionPane;
// Mengimpor KeyStroke untuk memasang kombinasi shortcut keyboard pada item menu
import javax.swing.KeyStroke;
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
        // Memasang menu bar File dan Bantuan beserta seluruh aksinya
        buatMenuBar();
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

    // Method ini menyusun menu bar berisi menu File dan Bantuan lengkap dengan aksi serta shortcut
    private void buatMenuBar() {
        // Membuat objek JMenuBar sebagai bilah menu utama di bagian atas frame
        JMenuBar menuBar = new JMenuBar();

        // Membuat menu File untuk menampung aksi sapaan massal dan keluar aplikasi
        JMenu menuFile = new JMenu("File");
        // Menetapkan tombol akses Alt+F sebagai improvisasi navigasi keyboard
        menuFile.setMnemonic(KeyEvent.VK_F);

        // Membuat item menu untuk menyapa seluruh hewan sekaligus
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        // Menambahkan shortcut Ctrl+S agar pengguna bisa menyapa semua hewan dari keyboard
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));
        // Memasang ActionListener agar dialog sapaan muncul saat item diklik
        itemSapaSemua.addActionListener(e -> JOptionPane.showMessageDialog(
                // Menjadikan frame ini sebagai induk posisi dialog
                this,
                // Pesan dialog sesuai ketentuan pada Gambar 4
                "Semua hewan senang disapa olehmu!",
                // Judul default dialog informasi
                "Message",
                // Menampilkan ikon informasi bawaan sistem operasi
                JOptionPane.INFORMATION_MESSAGE
        ));

        // Membuat item menu untuk keluar dari aplikasi dengan konfirmasi
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Menambahkan shortcut Ctrl+Q agar pengguna bisa keluar cepat dari keyboard
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK));
        // Memanggil method konfirmasi keluar yang sama dengan tombol X jendela
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        // Memasukkan item Sapa Semua Hewan ke dalam menu File
        menuFile.add(itemSapaSemua);
        // Menambahkan garis pemisah sebelum opsi Keluar sesuai Gambar 3
        menuFile.addSeparator();
        // Memasukkan item Keluar ke dalam menu File
        menuFile.add(itemKeluar);

        // Membuat menu Bantuan untuk menampilkan panduan penggunaan aplikasi
        JMenu menuBantuan = new JMenu("Bantuan");
        // Menetapkan tombol akses Alt+B sebagai improvisasi navigasi keyboard
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        // Membuat item menu Cara Interaksi di dalam menu Bantuan
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        // Menambahkan shortcut F1 sesuai standar umum menu bantuan aplikasi desktop
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        // Memasang ActionListener untuk menampilkan dialog petunjuk penggunaan
        itemCaraInteraksi.addActionListener(e -> JOptionPane.showMessageDialog(
                // Menjadikan frame ini sebagai induk posisi dialog
                this,
                // Menyusun tiga poin petunjuk interaksi sesuai Gambar 6
                "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        // Poin kedua menjelaskan interaksi klik gambar hewan
                        + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        // Poin ketiga menjelaskan interaksi tombol Sapa Mereka!
                        + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                // Menetapkan judul dialog menjadi Petunjuk sesuai ketentuan
                "Petunjuk",
                // Menampilkan ikon informasi bawaan sistem operasi
                JOptionPane.INFORMATION_MESSAGE
        ));

        // Memasukkan item Cara Interaksi ke dalam menu Bantuan
        menuBantuan.add(itemCaraInteraksi);

        // Menambahkan menu File ke dalam menu bar
        menuBar.add(menuFile);
        // Menambahkan menu Bantuan ke dalam menu bar
        menuBar.add(menuBantuan);
        // Memasang menu bar yang sudah lengkap ke frame utama
        setJMenuBar(menuBar);
    }

    // Method terpusat untuk menampilkan dialog konfirmasi sebelum menutup aplikasi
    private void konfirmasiKeluar() {
        // Menampilkan dialog pilihan Ya/Tidak dan menyimpan jawaban pengguna
        int pilihan = JOptionPane.showConfirmDialog(
                // Menjadikan frame ini sebagai induk posisi dialog
                this,
                // Pesan konfirmasi sesuai ketentuan bagian E
                "Kamu yakin gamau sapa mereka :(",
                // Judul dialog konfirmasi sesuai ketentuan bagian E
                "Konfirmasi Keluar",
                // Menggunakan tombol opsi Ya dan Tidak
                JOptionPane.YES_NO_OPTION,
                // Menampilkan ikon tanda tanya pada dialog konfirmasi
                JOptionPane.QUESTION_MESSAGE
        );
        // Mengecek apakah pengguna memilih tombol Ya untuk benar-benar keluar
        if (pilihan == JOptionPane.YES_OPTION) {
            // Menghentikan seluruh proses aplikasi secara bersih
            System.exit(0);
        }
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
