package frontend;

import backend.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmKategori extends JFrame {
    private JTextField txtIdKategori;
    private JTextField txtNama;
    private JTextField txtKeterangan;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JTextField txtCari;
    private JButton btnCari;
    private JTable tblKategori;

    public FrmKategori() {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    private void initComponents() {
        setTitle("Form Kategori");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        txtIdKategori = new JTextField(10);
        txtIdKategori.setEnabled(false);
        txtNama = new JTextField(25);
        txtKeterangan = new JTextField(25);

        btnSimpan = new JButton("Simpan");
        btnTambahBaru = new JButton("Tambah Baru");
        btnHapus = new JButton("Hapus");
        txtCari = new JTextField(18);
        btnCari = new JButton("Cari");

        tblKategori = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblKategori);
        scrollPane.setPreferredSize(new Dimension(520, 200));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("ID Kategori"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(txtIdKategori, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Nama Kategori"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtNama, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Keterangan"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtKeterangan, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(btnSimpan, gbc);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(0, 8, 4, 8));
        actionPanel.add(btnTambahBaru);
        actionPanel.add(btnHapus);
        actionPanel.add(txtCari);
        actionPanel.add(btnCari);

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

        btnSimpan.addActionListener(e -> btnSimpanActionPerformed(e));
        btnHapus.addActionListener(e -> btnHapusActionPerformed(e));
        btnTambahBaru.addActionListener(e -> btnTambahBaruActionPerformed(e));
        btnCari.addActionListener(e -> btnCariActionPerformed(e));

        tblKategori.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblKategoriMouseClicked(evt);
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    public void kosongkanForm() {
        txtIdKategori.setText("0");
        txtNama.setText("");
        txtKeterangan.setText("");
    }

    public void tampilkanData() {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        ArrayList<Kategori> list = new Kategori().getAll();
        Object[] rowData = new Object[3];

        tblKategori.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Kategori kat : list) {
            rowData[0] = kat.getIdkategori();
            rowData[1] = kat.getNama();
            rowData[2] = kat.getKeterangan();

            ((DefaultTableModel) tblKategori.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword) {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        ArrayList<Kategori> list = new Kategori().search(keyword);
        Object[] rowData = new Object[3];

        tblKategori.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Kategori kat : list) {
            rowData[0] = kat.getIdkategori();
            rowData[1] = kat.getNama();
            rowData[2] = kat.getKeterangan();

            ((DefaultTableModel) tblKategori.getModel()).addRow(rowData);
        }
    }

    private void btnSimpanActionPerformed(ActionEvent evt) {
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori harus diisi!");
            return;
        }
        Kategori kat = new Kategori();
        kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
        kat.setNama(txtNama.getText().trim());
        kat.setKeterangan(txtKeterangan.getText().trim());
        kat.save();
        txtIdKategori.setText(Integer.toString(kat.getIdkategori()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(ActionEvent evt) {
        int row = tblKategori.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu!");
            return;
        }
        DefaultTableModel model = (DefaultTableModel) tblKategori.getModel();
        Kategori kat = new Kategori().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        kat.delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(ActionEvent evt) {
        kosongkanForm();
    }

    private void btnCariActionPerformed(ActionEvent evt) {
        cari(txtCari.getText().trim());
    }

    private void tblKategoriMouseClicked(MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel) tblKategori.getModel();
        int row = tblKategori.getSelectedRow();
        if (row != -1) {
            txtIdKategori.setText(model.getValueAt(row, 0).toString());
            txtNama.setText(model.getValueAt(row, 1) != null ? model.getValueAt(row, 1).toString() : "");
            txtKeterangan.setText(model.getValueAt(row, 2) != null ? model.getValueAt(row, 2).toString() : "");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmKategori().setVisible(true));
    }
}
