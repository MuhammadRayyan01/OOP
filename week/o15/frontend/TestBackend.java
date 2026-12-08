package frontend;

import backend.*;

public class TestBackend {
    public static void main(String[] args) {
        // === 1. TEST KATEGORI ===
        Kategori kat1 = new Kategori("Novel", "Koleksi buku novel");
        Kategori kat2 = new Kategori("Referensi", "Buku referensi ilmiah");
        Kategori kat3 = new Kategori("Komik", "Komik anak-anak");

        kat1.save();
        kat2.save();
        kat3.save();

        kat2.setKeterangan("Koleksi buku referensi ilmiah");
        kat2.save();

        kat3.delete();

        System.out.println("=== Semua Kategori ===");
        for (Kategori k : new Kategori().getAll()) {
            System.out.println("ID: " + k.getIdkategori() + ", Nama: " + k.getNama() + ", Ket: " + k.getKeterangan());
        }

        System.out.println("=== Cari Kategori 'ilmiah' ===");
        for (Kategori k : new Kategori().search("ilmiah")) {
            System.out.println("Nama: " + k.getNama() + ", Ket: " + k.getKeterangan());
        }

        // === 2. TEST ANGGOTA ===
        Anggota agt1 = new Anggota("Budi Santoso", "Jl. Soekarno Hatta No. 9", "081234567890");
        Anggota agt2 = new Anggota("Siti Aminah", "Jl. Veteran No. 12", "085678901234");

        agt1.save();
        agt2.save();

        agt2.setAlamat("Jl. Veteran No. 15 Malang");
        agt2.save();

        System.out.println("\n=== Semua Anggota ===");
        for (Anggota a : new Anggota().getAll()) {
            System.out.println("ID: " + a.getIdanggota() + ", Nama: " + a.getNama() + ", Alamat: " + a.getAlamat());
        }

        // === 3. TEST BUKU ===
        Buku buku1 = new Buku(kat1, "Timun Mas", "Elex Media", "Bang Supit");
        Buku buku2 = new Buku(kat2, "Metode Linier", "Springer", "Alex Baldwin");
        Buku buku3 = new Buku(kat1, "Bintang Terang", "Erlangga", "Mat Sewoot");

        buku1.save();
        buku2.save();
        buku3.save();

        buku2.setJudul("Aljabar Linier");
        buku2.save();

        buku3.delete();

        System.out.println("\n=== Semua Buku ===");
        for (Buku b : new Buku().getAll()) {
            System.out.println("ID: " + b.getIdbuku() + ", Kategori: " + b.getKategori().getNama() + ", Judul: " + b.getJudul());
        }

        System.out.println("=== Cari Buku 'timun' ===");
        for (Buku b : new Buku().search("timun")) {
            System.out.println("Kategori: " + b.getKategori().getNama() + ", Judul: " + b.getJudul());
        }

        // === 4. TEST PEMINJAMAN ===
        Peminjaman p1 = new Peminjaman(agt1, buku1, "2026-12-08", "2026-12-15");
        p1.save();

        System.out.println("\n=== Semua Peminjaman ===");
        for (Peminjaman p : new Peminjaman().getAll()) {
            System.out.println("ID: " + p.getIdpeminjaman()
                    + ", Anggota: " + p.getAnggota().getNama()
                    + ", Buku: " + p.getBuku().getJudul()
                    + ", Pinjam: " + p.getTanggalpinjam()
                    + ", Kembali: " + p.getTanggalkembali());
        }
    }
}
