package org.example;

// Mengimpor kelas AWT untuk pengaturan layout, warna, kursor, dan ikon jendela
import java.awt.BorderLayout;
// Mengimpor kelas Color untuk pewarnaan komponen antarmuka
import java.awt.Color;
// Mengimpor kelas Cursor untuk mengubah kursor menjadi bentuk tangan saat diarahkan ke komponen interaktif
import java.awt.Cursor;
// Mengimpor kelas Dimension untuk menetapkan ukuran tetap kotak gambar 190x190 piksel
import java.awt.Dimension;
// Mengimpor kelas Font untuk mengatur ketebalan huruf label suara
import java.awt.Font;
// Mengimpor kelas Graphics2D untuk menggambar ikon jendela secara programatik
import java.awt.Graphics2D;
// Mengimpor kelas GridLayout untuk menyusun tiga kartu hewan dalam satu baris tiga kolom
import java.awt.GridLayout;
// Mengimpor kelas Image untuk mengubah ukuran gambar hewan secara proporsional tanpa memotong
import java.awt.Image;
// Mengimpor kelas RenderingHints agar gambar ikon terlihat halus
import java.awt.RenderingHints;
// Mengimpor kelas KeyEvent untuk mendefinisikan shortcut tombol keyboard pada menu
import java.awt.event.KeyEvent;
// Mengimpor kelas MouseAdapter untuk menangani event hover dan klik pada gambar hewan
import java.awt.event.MouseAdapter;
// Mengimpor kelas MouseEvent untuk membaca detail aksi mouse pada kartu hewan
import java.awt.event.MouseEvent;
// Mengimpor kelas WindowAdapter untuk menangani event tombol tutup (X) pada jendela
import java.awt.event.WindowAdapter;
// Mengimpor kelas WindowEvent untuk menerima informasi event penutupan jendela
import java.awt.event.WindowEvent;
// Mengimpor BufferedImage untuk menampung piksel ikon aplikasi
import java.awt.image.BufferedImage;
// Mengimpor File untuk mengecek keberadaan file gambar di folder project
import java.io.File;
// Mengimpor BorderFactory untuk memberi padding dan border sorotan biru pada gambar
import javax.swing.BorderFactory;
// Mengimpor ImageIcon untuk menampilkan gambar hewan pada JLabel
import javax.swing.ImageIcon;
// Mengimpor JButton untuk membuat tombol "Sapa Mereka!" di bagian bawah jendela
import javax.swing.JButton;
// Mengimpor JFrame sebagai kelas induk jendela utama aplikasi
import javax.swing.JFrame;
// Mengimpor JLabel untuk menampilkan gambar hewan, teks pengganti, dan suara hewan
import javax.swing.JLabel;
// Mengimpor JMenu untuk membuat menu File dan Bantuan pada menu bar
import javax.swing.JMenu;
// Mengimpor JMenuBar sebagai wadah menu utama di bagian atas jendela
import javax.swing.JMenuBar;
// Mengimpor JMenuItem untuk membuat pilihan aksi di dalam menu
import javax.swing.JMenuItem;
// Mengimpor JOptionPane untuk menampilkan dialog pesan dan konfirmasi
import javax.swing.JOptionPane;
// Mengimpor JPanel sebagai wadah tata letak galeri dan setiap kartu hewan
import javax.swing.JPanel;
// Mengimpor JPopupMenu untuk improvisasi menu klik kanan pada gambar hewan
import javax.swing.JPopupMenu;
// Mengimpor KeyStroke untuk memasang kombinasi shortcut keyboard pada item menu
import javax.swing.KeyStroke;
// Mengimpor SwingConstants untuk memusatkan posisi gambar dan teks pada JLabel
import javax.swing.SwingConstants;
// Mengimpor SwingUtilities agar UI dijalankan pada Event Dispatch Thread
import javax.swing.SwingUtilities;
// Mengimpor UIManager untuk menerapkan tampilan bawaan sistem operasi
import javax.swing.UIManager;
// Mengimpor Border untuk menyimpan tipe border normal dan border sorotan
import javax.swing.border.Border;

// Kelas utama mewarisi JFrame agar berperan langsung sebagai jendela aplikasi Galeri Hewan
public class Main extends JFrame {

    // Konstruktor menginisialisasi seluruh properti dasar jendela saat objek dibuat
    public Main() {
        // Memanggil method pengaturan frame agar kode konstruktor tetap terstruktur
        aturFrame();
        // Memasang menu bar File dan Bantuan beserta seluruh aksinya
        buatMenuBar();
        // Memasang panel galeri yang berisi tiga kartu hewan di bagian tengah frame
        add(buatPanelGaleri(), BorderLayout.CENTER);
        // Memasang tombol sapa di bagian bawah frame agar membentang selebar jendela
        add(buatTombolSapa(), BorderLayout.SOUTH);
        // Memasang WindowAdapter agar tombol X memanggil konfirmasi keluar yang sama dengan menu Keluar
        addWindowListener(new WindowAdapter() {
            // Dipanggil saat pengguna menekan tombol silang (X) pada pojok kanan atas jendela
            @Override
            public void windowClosing(WindowEvent e) {
                // Memanggil method konfirmasi keluar terpusat
                konfirmasiKeluar();
            }
        });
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

    // Method ini membuat panel tengah berisi tiga kartu hewan dalam satu baris tiga kolom
    private JPanel buatPanelGaleri() {
        // Menggunakan GridLayout 1 baris 3 kolom dengan jarak horizontal 20 piksel antarkartu
        JPanel panelGaleri = new JPanel(new GridLayout(1, 3, 20, 10));
        // Menetapkan warna latar belakang putih agar bersih sesuai tampilan pada Gambar 1
        panelGaleri.setBackground(Color.WHITE);
        // Memberi jarak (padding) di setiap sisi panel agar kartu tidak menempel ke tepi jendela
        panelGaleri.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));

        // Menambahkan kartu pertama (Anjing) menggunakan method pembuat kartu yang sama
        panelGaleri.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Halo! Ayo main lempar bola denganku!"));
        // Menambahkan kartu kedua (Kucing) di posisi tengah
        panelGaleri.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Meow~ Elus kepalaku dong!"));
        // Menambahkan kartu ketiga (Hamster) di posisi paling kanan
        panelGaleri.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Ciittt! Aku lagi nyimpen kuaci di pipi!"));

        // Mengembalikan panel galeri yang sudah berisi ketiga kartu hewan
        return panelGaleri;
    }

    // Method tunggal yang dipanggil berulang untuk membangun satu kartu hewan lengkap dengan mouse event
    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan) {
        // Membuat panel kartu dengan BorderLayout agar gambar di tengah dan label suara di bawah
        JPanel kartu = new JPanel(new BorderLayout(0, 12));
        // Menyamakan warna latar kartu menjadi putih agar menyatu dengan panel galeri
        kartu.setBackground(Color.WHITE);

        // Membuat label penampung gambar hewan dengan perataan tengah
        JLabel labelGambar = new JLabel("", SwingConstants.CENTER);
        // Menetapkan ukuran tetap 190x190 piksel sesuai ketentuan
        labelGambar.setPreferredSize(new Dimension(190, 190));
        // Mengubah kursor menjadi bentuk tangan saat diarahkan ke gambar sebagai penanda interaktif
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Menambahkan tooltip saat kursor diam di atas gambar sebagai improvisasi UX
        labelGambar.setToolTipText("Klik untuk menyapa " + namaHewan);

        // Menyiapkan border kosong selebar 2 piksel saat normal agar posisi gambar tidak bergeser saat hover
        Border borderNormal = BorderFactory.createEmptyBorder(2, 2, 2, 2);
        // Menyiapkan warna biru cerah untuk border dan teks saat kondisi hover
        Color warnaBiruSorotan = new Color(0, 102, 204);
        // Menyiapkan border garis biru selebar 2 piksel saat kursor masuk ke area gambar
        Border borderHover = BorderFactory.createLineBorder(warnaBiruSorotan, 2);
        // Memasang border normal pada keadaan awal sebelum hover terjadi
        labelGambar.setBorder(borderNormal);

        // Membungkus label gambar ke panel berpusat agar ukuran gambar selalu tepat 190x190 piksel
        JPanel pembungkusGambar = new JPanel();
        // Menjaga latar pembungkus tetap putih agar serasi dengan latar kartu
        pembungkusGambar.setBackground(Color.WHITE);
        // Memasukkan label gambar ke dalam panel pembungkus
        pembungkusGambar.add(labelGambar);

        // Mengecek keberadaan file gambar di folder root project
        File fileGambar = new File(namaFile);
        // Memuat dan mengubah ukuran gambar jika file ditemukan dan bukan direktori
        if (fileGambar.exists() && fileGambar.isFile()) {
            // Membaca gambar asli dari file menggunakan ImageIcon
            ImageIcon ikonAsli = new ImageIcon(namaFile);
            // Mengubah ukuran gambar menjadi 190x190 piksel secara halus tanpa memotong bagian gambar
            Image gambarSkala = ikonAsli.getImage().getScaledInstance(190, 190, Image.SCALE_SMOOTH);
            // Memasang gambar hasil perubahan ukuran ke dalam label
            labelGambar.setIcon(new ImageIcon(gambarSkala));
        // Menangani kasus ketika file gambar tidak ditemukan agar program tidak error
        } else {
            // Menampilkan teks pengganti nama file tidak ditemukan sesuai ketentuan
            labelGambar.setText("[" + namaFile + " tidak ditemukan]");
            // Mengaktifkan sifat opaque agar warna latar abu-abu terlihat pada JLabel
            labelGambar.setOpaque(true);
            // Mengatur latar belakang label pengganti menjadi abu-abu
            labelGambar.setBackground(Color.LIGHT_GRAY);
        }

        // Membuat label suara di bawah gambar dengan posisi teks rata tengah
        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        // Menggunakan huruf tebal sesuai ketentuan label suara
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 13));
        // Menetapkan warna teks awal menjadi hitam
        labelSuara.setForeground(Color.BLACK);

        // Membuat menu klik kanan sebagai improvisasi interaksi tambahan pada kartu hewan
        JPopupMenu popupMenu = new JPopupMenu();
        // Menambahkan opsi menu klik kanan untuk menyapa hewan ini secara langsung
        JMenuItem popupSapa = new JMenuItem("Sapa " + namaHewan);
        // Memasang aksi klik pada item popup untuk memunculkan dialog sapaan hewan terkait
        popupSapa.addActionListener(e -> JOptionPane.showMessageDialog(
                // Menjadikan frame ini sebagai induk posisi dialog
                this,
                // Format pesan sapaan sesuai ketentuan tabel mouseClicked
                namaHewan + " berkata: \"" + sapaan + "\"",
                // Judul dialog sesuai ketentuan tabel mouseClicked
                "Sapa " + namaHewan,
                // Menampilkan ikon informasi
                JOptionPane.INFORMATION_MESSAGE
        ));
        // Menambahkan opsi menu klik kanan kedua untuk menyapa semua hewan sekaligus
        JMenuItem popupSapaSemua = new JMenuItem("Sapa Semua Hewan");
        // Memasang aksi klik pada opsi kedua agar menampilkan dialog sapaan massal
        popupSapaSemua.addActionListener(e -> JOptionPane.showMessageDialog(
                // Menjadikan frame ini sebagai induk posisi dialog
                this,
                // Pesan dialog sapaan massal
                "Semua hewan senang disapa olehmu!",
                // Judul default dialog informasi
                "Message",
                // Menampilkan ikon informasi
                JOptionPane.INFORMATION_MESSAGE
        ));
        // Memasukkan opsi sapaan individu ke popup menu
        popupMenu.add(popupSapa);
        // Memasukkan opsi sapaan semua hewan ke popup menu
        popupMenu.add(popupSapaSemua);

        // Memasang MouseAdapter pada label gambar untuk menangani event hover, klik kiri, dan klik kanan
        labelGambar.addMouseListener(new MouseAdapter() {
            // Dipanggil saat kursor masuk ke area gambar hewan
            @Override
            public void mouseEntered(MouseEvent e) {
                // Memberi border biru pada gambar sebagai tanda sorotan aktif
                labelGambar.setBorder(borderHover);
                // Mengubah warna teks suara menjadi biru
                labelSuara.setForeground(warnaBiruSorotan);
                // Menambahkan tanda seru di akhir teks suara
                labelSuara.setText(suara + "!");
            }

            // Dipanggil saat kursor keluar dari area gambar hewan
            @Override
            public void mouseExited(MouseEvent e) {
                // Mengembalikan border gambar ke keadaan normal tanpa garis biru
                labelGambar.setBorder(borderNormal);
                // Mengembalikan warna teks suara menjadi hitam seperti semula
                labelSuara.setForeground(Color.BLACK);
                // Menghapus tanda seru agar teks suara kembali seperti semula
                labelSuara.setText(suara);
            }

            // Dipanggil saat gambar hewan diklik oleh pengguna
            @Override
            public void mouseClicked(MouseEvent e) {
                // Memastikan dialog sapaan hanya muncul saat tombol kiri mouse diklik
                if (SwingUtilities.isLeftMouseButton(e)) {
                    // Menampilkan dialog sapaan spesifik sesuai hewan yang diklik
                    JOptionPane.showMessageDialog(
                            // Menjadikan frame utama sebagai induk posisi dialog
                            Main.this,
                            // Menyusun pesan sapaan sesuai format yang ditentukan
                            namaHewan + " berkata: \"" + sapaan + "\"",
                            // Menetapkan judul dialog sesuai nama hewan yang diklik
                            "Sapa " + namaHewan,
                            // Menampilkan ikon informasi pada dialog
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }

            // Dipanggil saat tombol mouse ditekan untuk mendeteksi pemicu popup klik kanan
            @Override
            public void mousePressed(MouseEvent e) {
                // Menampilkan popup menu jika aksi mouse merupakan pemicu popup sistem
                tampilkanPopupJikaSesuai(e);
            }

            // Dipanggil saat tombol mouse dilepas untuk mendeteksi pemicu popup di Windows
            @Override
            public void mouseReleased(MouseEvent e) {
                // Menampilkan popup menu jika aksi mouse merupakan pemicu popup sistem
                tampilkanPopupJikaSesuai(e);
            }

            // Helper lokal untuk menampilkan popup menu klik kanan pada koordinat kursor
            private void tampilkanPopupJikaSesuai(MouseEvent e) {
                // Mengecek apakah event mouse merupakan pemicu menu konteks klik kanan
                if (e.isPopupTrigger()) {
                    // Menampilkan popup menu tepat di posisi kursor pada label gambar
                    popupMenu.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        // Menempatkan panel pembungkus gambar di bagian tengah kartu
        kartu.add(pembungkusGambar, BorderLayout.CENTER);
        // Menempatkan label suara di bagian bawah kartu
        kartu.add(labelSuara, BorderLayout.SOUTH);

        // Mengembalikan panel kartu yang sudah lengkap beserta event-nya
        return kartu;
    }

    // Method ini membuat tombol "Sapa Mereka!" di bagian bawah jendela
    private JButton buatTombolSapa() {
        // Membuat tombol dengan teks "Sapa Mereka!" sesuai ketentuan
        JButton tombolSapa = new JButton("Sapa Mereka!");
        // Mengatur huruf tombol menjadi tebal agar menonjol sebagai tombol aksi utama
        tombolSapa.setFont(new Font("SansSerif", Font.BOLD, 12));
        // Mengubah kursor menjadi bentuk tangan saat diarahkan ke tombol
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Menambahkan padding vertikal agar tinggi tombol nyaman diklik
        tombolSapa.setBorder(BorderFactory.createCompoundBorder(
                // Menjaga border bawaan tombol tetap rapi
                tombolSapa.getBorder(),
                // Memberi ruang ekstra di atas dan bawah teks tombol
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        // Memasang ActionListener untuk menampilkan dialog Sapaan Terkirim saat tombol diklik
        tombolSapa.addActionListener(e -> JOptionPane.showMessageDialog(
                // Menjadikan frame utama sebagai induk posisi dialog
                this,
                // Menyusun empat baris pesan sapaan sesuai Gambar 2
                "Halo teman-teman kecil!\n"
                        // Baris sapaan kedua menampilkan suara Anjing
                        + "Anjing: Guk Guk!\n"
                        // Baris sapaan ketiga menampilkan suara Kucing
                        + "Kucing: Meow Meow!\n"
                        // Baris sapaan keempat menampilkan suara Hamster
                        + "Hamster: Ciittt Cittt!",
                // Menetapkan judul dialog menjadi Sapaan Terkirim sesuai ketentuan
                "Sapaan Terkirim",
                // Menampilkan ikon informasi bawaan sistem operasi
                JOptionPane.INFORMATION_MESSAGE
        ));
        // Mengembalikan tombol yang sudah dikonfigurasi untuk dipasang di BorderLayout.SOUTH
        return tombolSapa;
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
