package backend;

import java.sql.*;
import java.util.ArrayList;

public class Peminjaman {
    private int idpeminjaman;
    private Anggota anggota = new Anggota();
    private Buku buku = new Buku();
    private String tanggalpinjam;
    private String tanggalkembali;

    public Peminjaman() {
    }

    public Peminjaman(Anggota anggota, Buku buku, String tanggalpinjam, String tanggalkembali) {
        this.anggota = anggota;
        this.buku = buku;
        this.tanggalpinjam = tanggalpinjam;
        this.tanggalkembali = tanggalkembali;
    }

    public int getIdpeminjaman() {
        return idpeminjaman;
    }

    public void setIdpeminjaman(int idpeminjaman) {
        this.idpeminjaman = idpeminjaman;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    public void setAnggota(Anggota anggota) {
        this.anggota = anggota;
    }

    public Buku getBuku() {
        return buku;
    }

    public void setBuku(Buku buku) {
        this.buku = buku;
    }

    public String getTanggalpinjam() {
        return tanggalpinjam;
    }

    public void setTanggalpinjam(String tanggalpinjam) {
        this.tanggalpinjam = tanggalpinjam;
    }

    public String getTanggalkembali() {
        return tanggalkembali;
    }

    public void setTanggalkembali(String tanggalkembali) {
        this.tanggalkembali = tanggalkembali;
    }

    private String formatSqlDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return "NULL";
        }
        String normalized = dateStr.trim().replace("/", "-");
        return "'" + DBHelper.escape(normalized) + "'";
    }

    private Peminjaman mapRow(ResultSet rs) throws SQLException {
        Peminjaman p = new Peminjaman();
        p.setIdpeminjaman(rs.getInt("idpeminjaman"));

        p.getAnggota().setIdanggota(rs.getInt("idanggota"));
        p.getAnggota().setNama(rs.getString("nama_anggota"));
        p.getAnggota().setAlamat(rs.getString("alamat"));
        p.getAnggota().setTelepon(rs.getString("telepon"));

        p.getBuku().setIdbuku(rs.getInt("idbuku"));
        p.getBuku().setJudul(rs.getString("judul"));
        p.getBuku().setPenerbit(rs.getString("penerbit"));
        p.getBuku().setPenulis(rs.getString("penulis"));
        p.getBuku().getKategori().setIdkategori(rs.getInt("idkategori"));
        p.getBuku().getKategori().setNama(rs.getString("nama_kategori"));
        p.getBuku().getKategori().setKeterangan(rs.getString("keterangan"));

        p.setTanggalpinjam(rs.getString("tanggalpinjam"));
        p.setTanggalkembali(rs.getString("tanggalkembali"));
        return p;
    }

    private static final String BASE_SELECT = "SELECT "
            + " p.idpeminjaman AS idpeminjaman, "
            + " p.tanggalpinjam AS tanggalpinjam, "
            + " p.tanggalkembali AS tanggalkembali, "
            + " a.idanggota AS idanggota, "
            + " a.nama AS nama_anggota, "
            + " a.alamat AS alamat, "
            + " a.telepon AS telepon, "
            + " b.idbuku AS idbuku, "
            + " b.judul AS judul, "
            + " b.penerbit AS penerbit, "
            + " b.penulis AS penulis, "
            + " k.idkategori AS idkategori, "
            + " k.nama AS nama_kategori, "
            + " k.keterangan AS keterangan "
            + " FROM peminjaman p "
            + " LEFT JOIN anggota a ON p.idanggota = a.idanggota "
            + " LEFT JOIN buku b ON p.idbuku = b.idbuku "
            + " LEFT JOIN kategori k ON b.idkategori = k.idkategori ";

    public Peminjaman getById(int id) {
        Peminjaman p = new Peminjaman();
        ResultSet rs = DBHelper.selectQuery(BASE_SELECT + " WHERE p.idpeminjaman = '" + id + "'");

        try {
            while (rs != null && rs.next()) {
                p = mapRow(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return p;
    }

    public ArrayList<Peminjaman> getAll() {
        ArrayList<Peminjaman> listPeminjaman = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery(BASE_SELECT);

        try {
            while (rs != null && rs.next()) {
                listPeminjaman.add(mapRow(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listPeminjaman;
    }

    public ArrayList<Peminjaman> search(String keyword) {
        ArrayList<Peminjaman> listPeminjaman = new ArrayList<>();
        String kw = DBHelper.escape(keyword);

        String sql = BASE_SELECT
                + " WHERE a.nama LIKE '%" + kw + "%' "
                + " OR b.judul LIKE '%" + kw + "%' "
                + " OR p.tanggalpinjam LIKE '%" + kw + "%' "
                + " OR p.tanggalkembali LIKE '%" + kw + "%' ";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {
                listPeminjaman.add(mapRow(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listPeminjaman;
    }

    public void save() {
        String tglPinjamSql = formatSqlDate(this.tanggalpinjam);
        String tglKembaliSql = formatSqlDate(this.tanggalkembali);

        if (getById(idpeminjaman).getIdpeminjaman() == 0) {
            String sql = "INSERT INTO peminjaman (idanggota, idbuku, tanggalpinjam, tanggalkembali) VALUES("
                    + " '" + this.getAnggota().getIdanggota() + "', "
                    + " '" + this.getBuku().getIdbuku() + "', "
                    + " " + tglPinjamSql + ", "
                    + " " + tglKembaliSql + " "
                    + " )";
            this.idpeminjaman = DBHelper.insertQueryGetId(sql);
        } else {
            String sql = "UPDATE peminjaman SET "
                    + " idanggota = '" + this.getAnggota().getIdanggota() + "', "
                    + " idbuku = '" + this.getBuku().getIdbuku() + "', "
                    + " tanggalpinjam = " + tglPinjamSql + ", "
                    + " tanggalkembali = " + tglKembaliSql + " "
                    + " WHERE idpeminjaman = '" + this.idpeminjaman + "'";
            DBHelper.executeQuery(sql);
        }
    }

    public void delete() {
        String sql = "DELETE FROM peminjaman WHERE idpeminjaman = '" + this.idpeminjaman + "'";
        DBHelper.executeQuery(sql);
    }
}
