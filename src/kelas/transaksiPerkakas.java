/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;

import java.util.Date;

public class transaksiPerkakas {
    private String idPeminjaman;
    private String namaSantri;
    private String nomorKamar;
    private Perkakas barang;
    private int jumlahDipinjam;
    private Date tanggalPinjam;
    private Date tanggalKembali;

    public transaksiPerkakas(String idPeminjaman, String namaSantri, String nomorKamar,
                             Perkakas barang, int jumlahDipinjam, Date tanggalPinjam) {
        this.idPeminjaman = idPeminjaman;
        this.namaSantri = namaSantri;
        this.nomorKamar = nomorKamar;
        this.barang = barang;
        this.jumlahDipinjam = jumlahDipinjam;
        this.tanggalPinjam = tanggalPinjam;
        if (barang != null) {
            barang.kurangiJumlah(jumlahDipinjam);
        }
    }

    public transaksiPerkakas(String idPeminjaman, String namaSantri, String nomorKamar,
                             Perkakas barang, int jumlahDipinjam, Date tanggalPinjam, Date tanggalKembali) {
        this(idPeminjaman, namaSantri, nomorKamar, barang, jumlahDipinjam, tanggalPinjam);
        this.tanggalKembali = tanggalKembali;
    }

    public String getIdPeminjaman() { return idPeminjaman; }
    public String getNamaSantri() { return namaSantri; }
    public String getNomorKamar() { return nomorKamar; }
    public Perkakas getBarang() { return barang; }
    public int getJumlahDipinjam() { return jumlahDipinjam; }
    public Date getTanggalPinjam() { return tanggalPinjam; }
    public Date getTanggalKembali() { return tanggalKembali; }

    public boolean bisaPinjam(int qty) {
        return barang != null && barang.bisaDipinjam(qty);
    }

    public void kembalikan(int qty, Date tglKembali) {
        this.tanggalKembali = tglKembali;
        if (barang != null) {
            barang.tambahJumlah(qty);
        }
    }
}