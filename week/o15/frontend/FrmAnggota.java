package frontend;

import backend.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmAnggota extends JFrame {
    private JTextField txtIdAnggota;
    private JTextField txtNama;
    private JTextField txtAlamat;
    private JTextField txtTelepon;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;
    private JTextField txtCari;
    private JButton btnCari;
    private JTable tblAnggota;

    public FrmAnggota() {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    private void initComponents() {
        setTitle("Form Anggota");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        txtIdAnggota = new JTextField(10);
        txtIdAnggota.setEnabled(false);
        txtNama = new JTextField(25);
        txtAlamat = new JTextField(25);
        txtTelepon = new JTextField(20);

        btnSimpan = new JButton("Simpan");
        btnTambahBaru = new JButton("Tambah Baru");
        btnHapus = new JButton("Hapus");
        txtCari = new JTextField(18);
        btnCari = new JButton("Cari");

        tblAnggota = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblAnggota);
        scrollPane.setPreferredSize(new Dimension(560, 200));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("ID Anggota"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(txtIdAnggota, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Nama"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtNama, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Alamat"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtAlamat, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Telepon"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtTelepon, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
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

        tblAnggota.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tblAnggotaMouseClicked(evt);
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    public void kosongkanForm() {
        txtIdAnggota.setText("0");
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");
    }

    public void tampilkanData() {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        ArrayList<Anggota> list = new Anggota().getAll();
        Object[] rowData = new Object[4];

        tblAnggota.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Anggota agt : list) {
            rowData[0] = agt.getIdanggota();
            rowData[1] = agt.getNama();
            rowData[2] = agt.getAlamat();
            rowData[3] = agt.getTelepon();

            ((DefaultTableModel) tblAnggota.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword) {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        ArrayList<Anggota> list = new Anggota().search(keyword);
        Object[] rowData = new Object[4];

        tblAnggota.setModel(new DefaultTableModel(new Object[][]{}, kolom));

        for (Anggota agt : list) {
            rowData[0] = agt.getIdanggota();
            rowData[1] = agt.getNama();
            rowData[2] = agt.getAlamat();
            rowData[3] = agt.getTelepon();

            ((DefaultTableModel) tblAnggota.getModel()).addRow(rowData);
        }
    }

    private void btnSimpanActionPerformed(ActionEvent evt) {
        if (txtNama.getText().trim().isEmpty()
                || txtAlamat.getText().trim().isEmpty()
                || txtTelepon.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama, Alamat, dan Telepon harus diisi!");
            return;
        }
        Anggota agt = new Anggota();
        agt.setIdanggota(Integer.parseInt(txtIdAnggota.getText()));
        agt.setNama(txtNama.getText().trim());
        agt.setAlamat(txtAlamat.getText().trim());
        agt.setTelepon(txtTelepon.getText().trim());
        agt.save();
        txtIdAnggota.setText(Integer.toString(agt.getIdanggota()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(ActionEvent evt) {
        int row = tblAnggota.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu!");
            return;
        }
        DefaultTableModel model = (DefaultTableModel) tblAnggota.getModel();
        Anggota agt = new Anggota().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        agt.delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(ActionEvent evt) {
        kosongkanForm();
    }

    private void btnCariActionPerformed(ActionEvent evt) {
        cari(txtCari.getText().trim());
    }

    private void tblAnggotaMouseClicked(MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel) tblAnggota.getModel();
        int row = tblAnggota.getSelectedRow();
        if (row != -1) {
            txtIdAnggota.setText(model.getValueAt(row, 0).toString());
            txtNama.setText(model.getValueAt(row, 1) != null ? model.getValueAt(row, 1).toString() : "");
            txtAlamat.setText(model.getValueAt(row, 2) != null ? model.getValueAt(row, 2).toString() : "");
            txtTelepon.setText(model.getValueAt(row, 3) != null ? model.getValueAt(row, 3).toString() : "");
        }
    }

    public static void main(String[] args) {
            DarkTheme.apply();
            SwingUtilities.invokeLater(() -> new FrmKategori().setVisible(true));
        }

}
