package aplikasiperhitungandiskon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PerhitunganDiskonFrame extends JFrame {

    private JLabel lblJudul, lblHarga, lblDiskon, lblKupon, lblHasil;
    private JTextField txtHargaAsli, txtKupon;
    private JComboBox<String> cmbDiskon;
    private JButton btnHitung;
    private JSlider sldDiskon;
    private JTextArea txtRiwayat;
    private JScrollPane scrollRiwayat;

    public PerhitunganDiskonFrame() {
        initComponents();
    }

    private void initComponents() {
        // === Inisialisasi Komponen ===
        lblJudul = new JLabel("Aplikasi Perhitungan Diskon", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));

        lblHarga = new JLabel("Masukkan Harga Asli:");
        txtHargaAsli = new JTextField();

        lblDiskon = new JLabel("Pilih Diskon:");
        cmbDiskon = new JComboBox<>(new String[]{"10%", "20%", "30%", "40%", "50%"});

        lblKupon = new JLabel("Masukkan Kode Kupon:");
        txtKupon = new JTextField();

        sldDiskon = new JSlider(0, 50, 0);
        sldDiskon.setMajorTickSpacing(10);
        sldDiskon.setPaintTicks(true);
        sldDiskon.setPaintLabels(true);
        sldDiskon.setBorder(BorderFactory.createTitledBorder("Diskon Tambahan (%)"));

        btnHitung = new JButton("Hitung");

        lblHasil = new JLabel("Harga Akhir: -");
        lblHasil.setFont(new Font("Segoe UI", Font.BOLD, 14));

        txtRiwayat = new JTextArea(8, 30);
        txtRiwayat.setEditable(false);
        txtRiwayat.setBorder(BorderFactory.createTitledBorder("Riwayat Perhitungan"));
        scrollRiwayat = new JScrollPane(txtRiwayat);

        // === Layout ===
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(lblJudul, gbc);

        gbc.gridy++;
        gbc.gridwidth = 1;
        add(lblHarga, gbc);
        gbc.gridx = 1;
        add(txtHargaAsli, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(lblDiskon, gbc);
        gbc.gridx = 1;
        add(cmbDiskon, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(lblKupon, gbc);
        gbc.gridx = 1;
        add(txtKupon, gbc);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        add(sldDiskon, gbc);

        gbc.gridy++;
        add(btnHitung, gbc);

        gbc.gridy++;
        add(lblHasil, gbc);

        gbc.gridy++;
        add(scrollRiwayat, gbc);

        // === EVENT LISTENERS ===

        // Batasi input hanya angka
        txtHargaAsli.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isDigit(c) && c != '.') {
                    evt.consume();
                    JOptionPane.showMessageDialog(null,
                            "Hanya boleh angka!",
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        // Hapus text saat fokus
        txtHargaAsli.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                txtHargaAsli.setText("");
            }
        });

        // Menampilkan diskon yang dipilih
        cmbDiskon.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                JOptionPane.showMessageDialog(this,
                        "Diskon dipilih: " + cmbDiskon.getSelectedItem(),
                        "Informasi", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Update label saat slider digeser
        sldDiskon.addChangeListener(e -> {
            lblDiskon.setText("Pilih Diskon: (" + sldDiskon.getValue() + "% tambahan)");
        });

        // Tombol Hitung
        btnHitung.addActionListener(e -> hitungDiskon());

        // === Frame Settings ===
        setTitle("Aplikasi Perhitungan Diskon");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 550);
        setLocationRelativeTo(null);
    }

    private void hitungDiskon() {
        try {
            double hargaAsli = Double.parseDouble(txtHargaAsli.getText());
            String diskonStr = cmbDiskon.getSelectedItem().toString().replace("%", "");
            double diskonCombo = Double.parseDouble(diskonStr);

            double diskonSlider = sldDiskon.getValue();
            double totalDiskon = diskonCombo + diskonSlider;

            // Kupon tambahan
            String kupon = txtKupon.getText().trim();
            if (kupon.equalsIgnoreCase("HEMAT10")) {
                totalDiskon += 10;
            } else if (kupon.equalsIgnoreCase("DISKON5")) {
                totalDiskon += 5;
            }

            if (totalDiskon > 80) totalDiskon = 80; // Batas maksimal diskon

            double penghematan = hargaAsli * totalDiskon / 100;
            double hargaAkhir = hargaAsli - penghematan;

            lblHasil.setText(String.format("Harga Akhir: Rp %.2f (Hemat: Rp %.2f / %.0f%%)",
                    hargaAkhir, penghematan, totalDiskon));

            txtRiwayat.append(String.format(
                    "Harga: Rp %.2f | Diskon: %.0f%% | Harga Akhir: Rp %.2f%n",
                    hargaAsli, totalDiskon, hargaAkhir));

            JOptionPane.showMessageDialog(this,
                    "Harga akhir: Rp " + String.format("%.2f", hargaAkhir),
                    "Hasil Perhitungan", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Masukkan harga dalam bentuk angka!",
                    "Error Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PerhitunganDiskonFrame().setVisible(true));
    }
}

    

