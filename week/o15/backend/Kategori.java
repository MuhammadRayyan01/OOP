package backend;

import java.sql.*;
import java.util.ArrayList;

public class Kategori {
    private int idkategori;
    private String nama;
    private String keterangan;

    public Kategori() {
    }

    public Kategori(String nama, String keterangan) {
        this.nama = nama;
        this.keterangan = keterangan;
    }

    public int getIdkategori() {
        return idkategori;
    }

    public void setIdkategori(int idkategori) {
        this.idkategori = idkategori;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    @Override
    public String toString() {
        return nama;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Kategori other = (Kategori) obj;
        return this.idkategori == other.idkategori;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idkategori);
    }

    public Kategori getById(int id) {
        Kategori kat = new Kategori();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM kategori WHERE idkategori = '" + id + "'");

        try {
            while (rs != null && rs.next()) {
                kat = new Kategori();
                kat.setIdkategori(rs.getInt("idkategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return kat;
    }

    public ArrayList<Kategori> getAll() {
        ArrayList<Kategori> listKategori = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM kategori");

        try {
            while (rs != null && rs.next()) {
                Kategori kat = new Kategori();
                kat.setIdkategori(rs.getInt("idkategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));

                listKategori.add(kat);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listKategori;
    }

    public ArrayList<Kategori> search(String keyword) {
        ArrayList<Kategori> listKategori = new ArrayList<>();
        String kw = DBHelper.escape(keyword);

        String sql = "SELECT * FROM kategori WHERE "
                + " nama LIKE '%" + kw + "%' "
                + " OR keterangan LIKE '%" + kw + "%' ";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {
                Kategori kat = new Kategori();
                kat.setIdkategori(rs.getInt("idkategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));

                listKategori.add(kat);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listKategori;
    }

    public void save() {
        if (getById(idkategori).getIdkategori() == 0) {
            String sql = "INSERT INTO kategori (nama, keterangan) VALUES("
                    + " '" + DBHelper.escape(this.nama) + "', "
                    + " '" + DBHelper.escape(this.keterangan) + "' "
                    + " )";
            this.idkategori = DBHelper.insertQueryGetId(sql);
        } else {
            String sql = "UPDATE kategori SET "
                    + " nama = '" + DBHelper.escape(this.nama) + "', "
                    + " keterangan = '" + DBHelper.escape(this.keterangan) + "' "
                    + " WHERE idkategori = '" + this.idkategori + "'";
            DBHelper.executeQuery(sql);
        }
    }

    public void delete() {
        String sql = "DELETE FROM kategori WHERE idkategori = '" + this.idkategori + "'";
        DBHelper.executeQuery(sql);
    }
}
