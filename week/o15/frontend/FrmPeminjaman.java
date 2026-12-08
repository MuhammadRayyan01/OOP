package frontend;

import backend.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmPeminjaman extends JFrame {
    private JTextField txtIdPeminjaman;
    private JTextField txtIdAnggota;
    private JButton btnCariAnggota;
    private JLabel lblNamaAnggota;
    private JTextField txtIdBuku;
    private JButton btnCariBuku;
    private JLabel lblJudulBuku;
    private JTextField txtTanggalPinjam;
    private JTextField txtTanggalKembali;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JTable tblPeminjaman;

    public FrmPeminjaman() {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    private void initComponents() {
        setTitle("Form Peminjaman");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        txtIdPeminjaman = new JTextField(10);
        txtIdPeminjaman.setEnabled(false);

        txtIdAnggota = new JTextField(10);
        btnCariAnggota = new JButton("Cari");
        lblNamaAnggota = new JLabel("Nama Anggota");

        txtIdBuku = new JTextField(10);
        btnCariBuku = new JButton("Cari");
        lblJudulBuku = new JLabel("Judul Buku");

        txtTanggalPinjam = new JTextField(15);
        txtTanggalKembali = new JTextField(15);

        btnSimpan = new JButton("Simpan");
        btnTambahBaru = new JButton("Tambah Baru");
        btnHapus = new JButton("Hapus");

        tblPeminjaman = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblPeminjaman);
        scrollPane.setPreferredSize(new Dimension(620, 210));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        // Row 0: ID
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("ID"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtIdPeminjaman, gbc);

        // Row 1: ID Anggota + Cari + Nama Anggota
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("ID Anggota"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtIdAnggota, gbc);
        gbc.gridx = 2;
        formPanel.add(btnCariAnggota, gbc);
        gbc.gridx = 3; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(lblNamaAnggota, gbc);

        // Row 2: ID Buku + Cari + Judul Buku
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("ID Buku"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtIdBuku, gbc);
        gbc.gridx = 2;
        formPanel.add(btnCariBuku, gbc);
        gbc.gridx = 3; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(lblJudulBuku, gbc);

        // Row 3: Tanggal Pinjam
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Tanggal Pinjam"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(txtTanggalPinjam, gbc);
        gbc.gridx = 3; gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Format: YYYY/MM/DD"), gbc);

        // Row 4: Tanggal Kembali
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Tanggal Kembali"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(txtTanggalKembali, gbc);
        gbc.gridx = 3; gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Format: YYYY/MM/DD (kosongkan jika belum kembali)"), gbc);

        // Row 5: Simpan
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        formPanel.add(btnSimpan, gbc);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(0, 8, 4, 8));
        actionPanel.add(btnTambahBaru);
        actionPanel.add(btnHapus);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(actionPanel, BorderLayout.SOUTH);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 6));
        mainPanel.add(topPanel, BorderLayout.NORTH);
        JPanel tableWrapper = new JPanel(new BorderLayout());
        tableWrapper.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        tableWrapper.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(tableWrapper, BorderLayout.CENTER);

        setContentPane(mainPanel);

        btnCariAnggota.addActionListener(e -> btnCariAnggotaActionPerformed(e));
        btnCariBuku.addActionListener(e -> btnCariBukuActionPerformed(e));
        btnSimpan.addActionListener(e -> btnSimpanActionPerformed(e));
        btnTambahBaru.addActionListener(e -> btnTambahBaruActionPerformed(e));
        btnHapus.addActionListener(e -> btnHapusActionPerformed(e));

        tblPeminjaman.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblPeminjamanMouseClicked(evt);
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    public void kosongkanForm() {
        txtIdPeminjaman.setText("0");
        txtIdAnggota.setText("");
        lblNamaAnggota.setText("Nama Anggota");
        txtIdBuku.setText("");
        lblJudulBuku.setText("Judul Buku");
        txtTanggalPinjam.setText("");
        txtTanggalKembali.setText("");
    }

    public void tampilkanData() {
        String[] kolom = {"ID", "Anggota", "Buku", "Tanggal Pinjam", "Tanggal Kembali"};
        ArrayList<Peminjaman> list = new Peminjaman().getAll();
        Object[] rowData = new Object[5];

        tblPeminjaman.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Peminjaman p : list) {
            rowData[0] = p.getIdpeminjaman();
            rowData[1] = p.getAnggota().getNama();
            rowData[2] = p.getBuku().getJudul();
            rowData[3] = p.getTanggalpinjam();
            rowData[4] = p.getTanggalkembali() != null ? p.getTanggalkembali() : "";

            ((DefaultTableModel) tblPeminjaman.getModel()).addRow(rowData);
        }
    }

    private void btnCariAnggotaActionPerformed(ActionEvent evt) {
        String text = txtIdAnggota.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan ID Anggota terlebih dahulu!");
            return;
        }
        try {
            int id = Integer.parseInt(text);
            Anggota agt = new Anggota().getById(id);
            if (agt.getIdanggota() != 0) {
                lblNamaAnggota.setText(agt.getNama());
            } else {
                lblNamaAnggota.setText("Anggota tidak ditemukan!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID Anggota harus berupa angka!");
        }
    }

    private void btnCariBukuActionPerformed(ActionEvent evt) {
        String text = txtIdBuku.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan ID Buku terlebih dahulu!");
            return;
        }
        try {
            int id = Integer.parseInt(text);
            Buku buku = new Buku().getById(id);
            if (buku.getIdbuku() != 0) {
                lblJudulBuku.setText(buku.getJudul());
            } else {
                lblJudulBuku.setText("Buku tidak ditemukan!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID Buku harus berupa angka!");
        }
    }

    private void btnSimpanActionPerformed(ActionEvent evt) {
        int idAnggota;
        int idBuku;
        try {
            idAnggota = Integer.parseInt(txtIdAnggota.getText().trim());
            idBuku = Integer.parseInt(txtIdBuku.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID Anggota dan ID Buku harus berupa angka!");
            return;
        }

        Anggota agt = new Anggota().getById(idAnggota);
        if (agt.getIdanggota() == 0) {
            JOptionPane.showMessageDialog(this, "Anggota dengan ID " + idAnggota + " tidak ditemukan!");
            return;
        }
        lblNamaAnggota.setText(agt.getNama());

        Buku buku = new Buku().getById(idBuku);
        if (buku.getIdbuku() == 0) {
            JOptionPane.showMessageDialog(this, "Buku dengan ID " + idBuku + " tidak ditemukan!");
            return;
        }
        lblJudulBuku.setText(buku.getJudul());

        String tglPinjam = txtTanggalPinjam.getText().trim();
        String tglKembali = txtTanggalKembali.getText().trim();
        if (tglPinjam.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal Pinjam harus diisi (Format: YYYY/MM/DD atau YYYY-MM-DD)!");
            return;
        }

        Peminjaman p = new Peminjaman();
        p.setIdpeminjaman(Integer.parseInt(txtIdPeminjaman.getText()));
        p.setAnggota(agt);
        p.setBuku(buku);
        p.setTanggalpinjam(tglPinjam);
        p.setTanggalkembali(tglKembali);
        p.save();

        txtIdPeminjaman.setText(Integer.toString(p.getIdpeminjaman()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(ActionEvent evt) {
        int row = tblPeminjaman.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu!");
            return;
        }
        DefaultTableModel model = (DefaultTableModel) tblPeminjaman.getModel();
        Peminjaman p = new Peminjaman().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        p.delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(ActionEvent evt) {
        kosongkanForm();
    }

    private void tblPeminjamanMouseClicked(MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel) tblPeminjaman.getModel();
        int row = tblPeminjaman.getSelectedRow();
        if (row != -1) {
            Peminjaman p = new Peminjaman().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

            txtIdPeminjaman.setText(String.valueOf(p.getIdpeminjaman()));
            txtIdAnggota.setText(String.valueOf(p.getAnggota().getIdanggota()));
            lblNamaAnggota.setText(p.getAnggota().getNama() != null ? p.getAnggota().getNama() : "Nama Anggota");
            txtIdBuku.setText(String.valueOf(p.getBuku().getIdbuku()));
            lblJudulBuku.setText(p.getBuku().getJudul() != null ? p.getBuku().getJudul() : "Judul Buku");
            txtTanggalPinjam.setText(p.getTanggalpinjam() != null ? p.getTanggalpinjam() : "");
            txtTanggalKembali.setText(p.getTanggalkembali() != null ? p.getTanggalkembali() : "");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmPeminjaman().setVisible(true));
    }
}
