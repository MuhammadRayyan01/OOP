package backend;

import java.sql.*;
import java.util.ArrayList;

public class Anggota {
    private int idanggota;
    private String nama;
    private String alamat;
    private String telepon;

    public Anggota() {
    }

    public Anggota(String nama, String alamat, String telepon) {
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
    }

    public int getIdanggota() {
        return idanggota;
    }

    public void setIdanggota(int idanggota) {
        this.idanggota = idanggota;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public Anggota getById(int id) {
        Anggota agt = new Anggota();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM anggota WHERE idanggota = '" + id + "'");

        try {
            while (rs != null && rs.next()) {
                agt = new Anggota();
                agt.setIdanggota(rs.getInt("idanggota"));
                agt.setNama(rs.getString("nama"));
                agt.setAlamat(rs.getString("alamat"));
                agt.setTelepon(rs.getString("telepon"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return agt;
    }

    public ArrayList<Anggota> getAll() {
        ArrayList<Anggota> listAnggota = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM anggota");

        try {
            while (rs != null && rs.next()) {
                Anggota agt = new Anggota();
                agt.setIdanggota(rs.getInt("idanggota"));
                agt.setNama(rs.getString("nama"));
                agt.setAlamat(rs.getString("alamat"));
                agt.setTelepon(rs.getString("telepon"));

                listAnggota.add(agt);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listAnggota;
    }

    public ArrayList<Anggota> search(String keyword) {
        ArrayList<Anggota> listAnggota = new ArrayList<>();
        String kw = DBHelper.escape(keyword);

        String sql = "SELECT * FROM anggota WHERE "
                + " nama LIKE '%" + kw + "%' "
                + " OR alamat LIKE '%" + kw + "%' "
                + " OR telepon LIKE '%" + kw + "%' ";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {
                Anggota agt = new Anggota();
                agt.setIdanggota(rs.getInt("idanggota"));
                agt.setNama(rs.getString("nama"));
                agt.setAlamat(rs.getString("alamat"));
                agt.setTelepon(rs.getString("telepon"));

                listAnggota.add(agt);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listAnggota;
    }

    public void save() {
        if (getById(idanggota).getIdanggota() == 0) {
            String sql = "INSERT INTO anggota (nama, alamat, telepon) VALUES("
                    + " '" + DBHelper.escape(this.nama) + "', "
                    + " '" + DBHelper.escape(this.alamat) + "', "
                    + " '" + DBHelper.escape(this.telepon) + "' "
                    + " )";
            this.idanggota = DBHelper.insertQueryGetId(sql);
        } else {
            String sql = "UPDATE anggota SET "
                    + " nama = '" + DBHelper.escape(this.nama) + "', "
                    + " alamat = '" + DBHelper.escape(this.alamat) + "', "
                    + " telepon = '" + DBHelper.escape(this.telepon) + "' "
                    + " WHERE idanggota = '" + this.idanggota + "'";
            DBHelper.executeQuery(sql);
        }
    }

    public void delete() {
        String sql = "DELETE FROM anggota WHERE idanggota = '" + this.idanggota + "'";
        DBHelper.executeQuery(sql);
    }
}
