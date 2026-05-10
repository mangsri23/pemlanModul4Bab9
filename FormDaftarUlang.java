import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import java.awt.*;
import java.awt.event.*;

public class FormDaftarUlang extends JFrame {

    JTextField tfNama, tfNISN, tfEmail, tfNoHP, tfAsalSekolah;
    JComboBox<String> cbJurusan;
    JRadioButton rbLaki, rbPerempuan;
    JTextArea taAlamat;
    JButton btnSubmit, btnReset;

    public FormDaftarUlang() {

        // Pengaturan Frame
        setTitle("Form Online Daftar Ulang Mahasiswa Baru");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Warna Background
        Color bgColor = new Color(230, 240, 255);

        JPanel panel = new JPanel();
        panel.setBackground(bgColor);
        panel.setLayout(null);

        // Judul
        JLabel title = new JLabel("FORM DAFTAR ULANG MAHASISWA BARU");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(70, 20, 500, 30);
        panel.add(title);

        // Label dan Input
        JLabel lblNama = new JLabel("Nama Lengkap");
        lblNama.setBounds(50, 80, 150, 25);
        panel.add(lblNama);

        tfNama = new JTextField();
        tfNama.setBounds(220, 80, 300, 25);
        panel.add(tfNama);

        JLabel lblNISN = new JLabel("NISN");
        lblNISN.setBounds(50, 120, 150, 25);
        panel.add(lblNISN);

        tfNISN = new JTextField();
        tfNISN.setBounds(220, 120, 300, 25);
        panel.add(tfNISN);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(50, 160, 150, 25);
        panel.add(lblEmail);

        tfEmail = new JTextField();
        tfEmail.setBounds(220, 160, 300, 25);
        panel.add(tfEmail);

        JLabel lblHP = new JLabel("No HP");
        lblHP.setBounds(50, 200, 150, 25);
        panel.add(lblHP);

        tfNoHP = new JTextField();
        tfNoHP.setBounds(220, 200, 300, 25);
        panel.add(tfNoHP);

        JLabel lblGender = new JLabel("Jenis Kelamin");
        lblGender.setBounds(50, 240, 150, 25);
        panel.add(lblGender);

        rbLaki = new JRadioButton("Laki-laki");
        rbPerempuan = new JRadioButton("Perempuan");

        rbLaki.setBackground(bgColor);
        rbPerempuan.setBackground(bgColor);

        rbLaki.setBounds(220, 240, 100, 25);
        rbPerempuan.setBounds(330, 240, 120, 25);

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbLaki);
        bg.add(rbPerempuan);

        panel.add(rbLaki);
        panel.add(rbPerempuan);

        JLabel lblSekolah = new JLabel("Asal Sekolah");
        lblSekolah.setBounds(50, 280, 150, 25);
        panel.add(lblSekolah);

        tfAsalSekolah = new JTextField();
        tfAsalSekolah.setBounds(220, 280, 300, 25);
        panel.add(tfAsalSekolah);

        JLabel lblJurusan = new JLabel("Pilihan Jurusan");
        lblJurusan.setBounds(50, 320, 150, 25);
        panel.add(lblJurusan);

        String jurusan[] = {
                "-- Pilih Jurusan --",
                "Teknik Informatika",
                "Sistem Informasi",
                "Teknologi Informasi",
                "Teknik Komputer",
                "Pendidikan Teknologi Informasi"
        };

        cbJurusan = new JComboBox<>(jurusan);
        cbJurusan.setBounds(220, 320, 300, 25);
        panel.add(cbJurusan);

        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setBounds(50, 360, 150, 25);
        panel.add(lblAlamat);

        taAlamat = new JTextArea();
        JScrollPane scroll = new JScrollPane(taAlamat);
        scroll.setBounds(220, 360, 300, 100);
        panel.add(scroll);

        // Tombol
        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(170, 500, 100, 35);
        btnSubmit.setBackground(new Color(70, 130, 180));
        btnSubmit.setForeground(Color.WHITE);

        btnReset = new JButton("Reset");
        btnReset.setBounds(320, 500, 100, 35);
        btnReset.setBackground(new Color(220, 20, 60));
        btnReset.setForeground(Color.WHITE);

        panel.add(btnSubmit);
        panel.add(btnReset);

        // Action Submit
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Validasi Form
                if (tfNama.getText().isEmpty() ||
                        tfNISN.getText().isEmpty() ||
                        tfEmail.getText().isEmpty() ||
                        tfNoHP.getText().isEmpty() ||
                        tfAsalSekolah.getText().isEmpty() ||
                        taAlamat.getText().isEmpty() ||
                        cbJurusan.getSelectedIndex() == 0 ||
                        (!rbLaki.isSelected() && !rbPerempuan.isSelected())) {

                    JOptionPane.showMessageDialog(null,
                            "Semua kolom harus diisi!",
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE);

                } else {

                    // Konfirmasi
                    int pilih = JOptionPane.showConfirmDialog(
                            null,
                            "Apakah anda yakin data yang Anda isi sudah benar?",
                            "Konfirmasi",
                            JOptionPane.OK_CANCEL_OPTION
                    );

                    // Jika OK
                    if (pilih == JOptionPane.OK_OPTION) {

                        tampilkanData();
                    }
                }
            }
        });

        // Action Reset
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                tfNama.setText("");
                tfNISN.setText("");
                tfEmail.setText("");
                tfNoHP.setText("");
                tfAsalSekolah.setText("");
                taAlamat.setText("");
                cbJurusan.setSelectedIndex(0);
                bg.clearSelection();
            }
        });

        add(panel);
    }

    // Method Menampilkan Data
    public void tampilkanData() {

        JFrame hasil = new JFrame("Data Mahasiswa");
        hasil.setSize(500, 500);
        hasil.setLocationRelativeTo(null);

        JPanel panelHasil = new JPanel();
        panelHasil.setLayout(new BorderLayout());

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));

        String gender = rbLaki.isSelected() ? "Laki-laki" : "Perempuan";

        area.setText(
                "===== DATA MAHASISWA BARU =====\n\n" +
                        "Nama             : " + tfNama.getText() + "\n" +
                        "NISN             : " + tfNISN.getText() + "\n" +
                        "Email            : " + tfEmail.getText() + "\n" +
                        "No HP            : " + tfNoHP.getText() + "\n" +
                        "Jenis Kelamin    : " + gender + "\n" +
                        "Asal Sekolah     : " + tfAsalSekolah.getText() + "\n" +
                        "Jurusan          : " + cbJurusan.getSelectedItem() + "\n" +
                        "Alamat           : " + taAlamat.getText()
        );

        panelHasil.add(new JScrollPane(area), BorderLayout.CENTER);

        hasil.add(panelHasil);
        hasil.setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormDaftarUlang().setVisible(true);
            }
        });
    }
}
