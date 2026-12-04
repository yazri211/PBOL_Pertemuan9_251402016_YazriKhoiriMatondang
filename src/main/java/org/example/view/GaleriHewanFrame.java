package org.example.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import org.example.model.Hewan;
import org.example.util.IkonUtil;

// Frame utama aplikasi Galeri Hewan yang mengelola tampilan, menu, kartu hewan, dan event
public class GaleriHewanFrame extends JFrame {

    public GaleriHewanFrame() {
        aturFrame();
        buatMenuBar();
        add(buatPanelGaleri(), BorderLayout.CENTER);
        add(buatTombolSapa(), BorderLayout.SOUTH);

        // Cegat tombol X jendela agar memanggil dialog konfirmasi keluar yang sama dengan menu Keluar
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                konfirmasiKeluar();
            }
        });
    }

    private void aturFrame() {
        setTitle("Galeri Hewan");
        setSize(750, 480);
        // Pusatkan jendela di tengah layar saat pertama kali tampil
        setLocationRelativeTo(null);
        // Nonaktifkan tutup langsung agar WindowListener yang menangani proses keluar
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);
        setIconImage(IkonUtil.buatIkonAplikasi());
    }

    private void buatMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        menuFile.setMnemonic(KeyEvent.VK_F);

        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));
        itemSapaSemua.addActionListener(e -> tampilkanDialogSapaSemua());

        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK));
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        menuFile.add(itemSapaSemua);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);

        JMenu menuBantuan = new JMenu("Bantuan");
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        itemCaraInteraksi.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                "Petunjuk",
                JOptionPane.INFORMATION_MESSAGE
        ));

        menuBantuan.add(itemCaraInteraksi);

        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        setJMenuBar(menuBar);
    }

    private JPanel buatPanelGaleri() {
        // Susun tiga kartu hewan dalam satu baris tiga kolom dengan padding di setiap sisi
        JPanel panelGaleri = new JPanel(new GridLayout(1, 3, 20, 10));
        panelGaleri.setBackground(Color.WHITE);
        panelGaleri.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));

        Hewan[] daftarHewan = {
                new Hewan("Anjing", "dog.jpg", "Guk Guk", "Halo! Ayo main lempar bola denganku!"),
                new Hewan("Kucing", "cat.jpg", "Meow Meow", "Meow~ Elus kepalaku dong!"),
                new Hewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Ciittt! Aku lagi nyimpen kuaci di pipi!")
        };

        // Bangun ketiga kartu menggunakan satu method yang sama secara berulang
        for (Hewan hewan : daftarHewan) {
            panelGaleri.add(buatKartuHewan(hewan));
        }

        return panelGaleri;
    }

    private JPanel buatKartuHewan(Hewan hewan) {
        JPanel kartu = new JPanel(new BorderLayout(0, 12));
        kartu.setBackground(Color.WHITE);

        JLabel labelGambar = new JLabel("", SwingConstants.CENTER);
        labelGambar.setPreferredSize(new Dimension(190, 190));
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labelGambar.setToolTipText("Klik untuk menyapa " + hewan.getNama());

        // Gunakan border kosong selebar 2px saat normal agar posisi gambar tidak bergeser ketika border biru muncul
        Border borderNormal = BorderFactory.createEmptyBorder(2, 2, 2, 2);
        Color warnaBiruSorotan = new Color(0, 102, 204);
        Border borderHover = BorderFactory.createLineBorder(warnaBiruSorotan, 2);
        labelGambar.setBorder(borderNormal);

        JPanel pembungkusGambar = new JPanel();
        pembungkusGambar.setBackground(Color.WHITE);
        pembungkusGambar.add(labelGambar);

        File fileGambar = new File(hewan.getNamaFile());
        if (fileGambar.exists() && fileGambar.isFile()) {
            // Ubah ukuran gambar menjadi tepat 190x190 piksel tanpa memotong bagian gambar
            ImageIcon ikonAsli = new ImageIcon(hewan.getNamaFile());
            Image gambarSkala = ikonAsli.getImage().getScaledInstance(190, 190, Image.SCALE_SMOOTH);
            labelGambar.setIcon(new ImageIcon(gambarSkala));
        } else {
            // Tampilkan teks pengganti berlatar abu-abu jika file tidak ditemukan agar aplikasi tidak error
            labelGambar.setText("[" + hewan.getNamaFile() + " tidak ditemukan]");
            labelGambar.setOpaque(true);
            labelGambar.setBackground(Color.LIGHT_GRAY);
        }

        JLabel labelSuara = new JLabel(hewan.getSuara(), SwingConstants.CENTER);
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 13));
        labelSuara.setForeground(Color.BLACK);

        // Siapkan menu klik kanan sebagai improvisasi interaksi cepat pada tiap gambar
        JPopupMenu popupMenu = buatPopupMenuHewan(hewan);

        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                labelGambar.setBorder(borderHover);
                labelSuara.setForeground(warnaBiruSorotan);
                labelSuara.setText(hewan.getSuara() + "!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                labelGambar.setBorder(borderNormal);
                labelSuara.setForeground(Color.BLACK);
                labelSuara.setText(hewan.getSuara());
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                // Hanya tampilkan dialog sapaan saat klik kiri agar tidak bertabrakan dengan klik kanan popup menu
                if (SwingUtilities.isLeftMouseButton(e)) {
                    tampilkanDialogSapaHewan(hewan);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                tampilkanPopupJikaSesuai(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                tampilkanPopupJikaSesuai(e);
            }

            private void tampilkanPopupJikaSesuai(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popupMenu.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        kartu.add(pembungkusGambar, BorderLayout.CENTER);
        kartu.add(labelSuara, BorderLayout.SOUTH);
        return kartu;
    }

    private JPopupMenu buatPopupMenuHewan(Hewan hewan) {
        JPopupMenu popupMenu = new JPopupMenu();

        JMenuItem popupSapa = new JMenuItem("Sapa " + hewan.getNama());
        popupSapa.addActionListener(e -> tampilkanDialogSapaHewan(hewan));

        JMenuItem popupSapaSemua = new JMenuItem("Sapa Semua Hewan");
        popupSapaSemua.addActionListener(e -> tampilkanDialogSapaSemua());

        popupMenu.add(popupSapa);
        popupMenu.add(popupSapaSemua);
        return popupMenu;
    }

    private JButton buatTombolSapa() {
        JButton tombolSapa = new JButton("Sapa Mereka!");
        tombolSapa.setFont(new Font("SansSerif", Font.BOLD, 12));
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombolSapa.setBorder(BorderFactory.createCompoundBorder(
                tombolSapa.getBorder(),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        tombolSapa.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Halo teman-teman kecil!\n"
                        + "Anjing: Guk Guk!\n"
                        + "Kucing: Meow Meow!\n"
                        + "Hamster: Ciittt Cittt!",
                "Sapaan Terkirim",
                JOptionPane.INFORMATION_MESSAGE
        ));
        return tombolSapa;
    }

    private void tampilkanDialogSapaHewan(Hewan hewan) {
        JOptionPane.showMessageDialog(
                this,
                hewan.getNama() + " berkata: \"" + hewan.getSapaan() + "\"",
                "Sapa " + hewan.getNama(),
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void tampilkanDialogSapaSemua() {
        JOptionPane.showMessageDialog(
                this,
                "Semua hewan senang disapa olehmu!",
                "Message",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Method terpusat untuk konfirmasi keluar yang dipanggil oleh tombol X dan menu Keluar
    private void konfirmasiKeluar() {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (pilihan == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
