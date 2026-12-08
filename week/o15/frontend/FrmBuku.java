package frontend;

import backend.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmBuku extends JFrame {
    private JTextField txtIdBuku;
    private JComboBox<Kategori> cmbKategori;
    private JTextField txtJudul;
    private JTextField txtPenerbit;
    private JTextField txtPenulis;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JTextField txtCari;
    private JButton btnCari;
    private JTable tblBuku;

    public FrmBuku() {
        initComponents();
        tampilkanData();
        tampilkanCmbKategori();
        kosongkanForm();
    }

    private void initComponents() {
        setTitle("Form Buku");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        txtIdBuku = new JTextField(10);
        txtIdBuku.setEnabled(false);
        cmbKategori = new JComboBox<>();
        txtJudul = new JTextField(28);
        txtPenerbit = new JTextField(20);
        txtPenulis = new JTextField(20);

        btnSimpan = new JButton("Simpan");
        btnTambahBaru = new JButton("Tambah Baru");
        btnHapus = new JButton("Hapus");
        txtCari = new JTextField(18);
        btnCari = new JButton("Cari");

        tblBuku = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblBuku);
        scrollPane.setPreferredSize(new Dimension(600, 210));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("ID Buku"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(txtIdBuku, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Kategori"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(cmbKategori, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Judul"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtJudul, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Penerbit"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtPenerbit, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Penulis"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtPenulis, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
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

        tblBuku.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblBukuMouseClicked(evt);
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    public void kosongkanForm() {
        txtIdBuku.setText("0");
        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }
        txtJudul.setText("");
        txtPenulis.setText("");
        txtPenerbit.setText("");
    }

    public void tampilkanData() {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        ArrayList<Buku> list = new Buku().getAll();
        Object[] rowData = new Object[5];

        tblBuku.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (int i = 0; i < list.size(); i++) {
            rowData[0] = list.get(i).getIdbuku();
            rowData[1] = list.get(i).getKategori().getNama();
            rowData[2] = list.get(i).getJudul();
            rowData[3] = list.get(i).getPenulis();
            rowData[4] = list.get(i).getPenerbit();

            ((DefaultTableModel) tblBuku.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword) {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        ArrayList<Buku> list = new Buku().search(keyword);
        Object[] rowData = new Object[5];

        tblBuku.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Buku buku : list) {
            rowData[0] = buku.getIdbuku();
            rowData[1] = buku.getKategori().getNama();
            rowData[2] = buku.getJudul();
            rowData[3] = buku.getPenulis();
            rowData[4] = buku.getPenerbit();

            ((DefaultTableModel) tblBuku.getModel()).addRow(rowData);
        }
    }

    public void tampilkanCmbKategori() {
        ArrayList<Kategori> list = new Kategori().getAll();
        cmbKategori.setModel(new DefaultComboBoxModel<>(list.toArray(new Kategori[0])));
    }

    private void btnSimpanActionPerformed(ActionEvent evt) {
        if (cmbKategori.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Tambahkan data kategori terlebih dahulu!");
            return;
        }
        if (txtJudul.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul buku harus diisi!");
            return;
        }

        Buku buku = new Buku();
        buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
        buku.setKategori((Kategori) cmbKategori.getSelectedItem());
        buku.setJudul(txtJudul.getText().trim());
        buku.setPenulis(txtPenulis.getText().trim());
        buku.setPenerbit(txtPenerbit.getText().trim());
        buku.save();

        txtIdBuku.setText(Integer.toString(buku.getIdbuku()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(ActionEvent evt) {
        int row = tblBuku.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu!");
            return;
        }
        DefaultTableModel model = (DefaultTableModel) tblBuku.getModel();
        Buku buku = new Buku().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        buku.delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(ActionEvent evt) {
        kosongkanForm();
    }

    private void btnCariActionPerformed(ActionEvent evt) {
        cari(txtCari.getText().trim());
    }

    private void tblBukuMouseClicked(MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel) tblBuku.getModel();
        int row = tblBuku.getSelectedRow();
        if (row != -1) {
            Buku buku = new Buku().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

            txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
            cmbKategori.getModel().setSelectedItem(buku.getKategori());
            txtJudul.setText(buku.getJudul() != null ? buku.getJudul() : "");
            txtPenerbit.setText(buku.getPenerbit() != null ? buku.getPenerbit() : "");
            txtPenulis.setText(buku.getPenulis() != null ? buku.getPenulis() : "");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmBuku().setVisible(true));
    }
}
