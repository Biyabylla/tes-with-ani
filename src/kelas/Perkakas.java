/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

/**
 *
 * @author Nabila
 */
public class Perkakas extends koneksi {

    private String id;
    private String nama;
    private int jumlah; 
    private String status;
    private Connection koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;

    public Perkakas() {
        koneksi = super.connect();
    }

    public String getIdBarang() {
        return id;
    }

    public String getNamaBarang() {
        return nama;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public boolean bisaDipinjam(int qty) {
        return qty > 0 && jumlah >= qty;
    }

    public void kurangiJumlah(int qty) {
        if (qty <= 0) {
            return;
        }
        jumlah = Math.max(0, jumlah - qty);
    }

    public void tambahJumlah(int qty) {
        if (qty <= 0) {
            return;
        }
        jumlah += qty;
    }

    public String toString() {
        return id + " - " + nama + " (stok: " + jumlah + ")";
    }
    
    public void tambahBarang() {
        query = "INSERT INTO barang (id_barang, nama_barang, jumlah, jumlah_awal, status) VALUES (?, ?, ?, ?, ?)";
        
        try {
            ps = koneksi.prepareStatement(query);
        ps.setString(1, id);
        ps.setString(2, nama);
        ps.setInt(3, jumlah);
        ps.setString(4, status);
        ps.executeUpdate();
        ps.close();
        JOptionPane.showMessageDialog(null, "Data Berhasil Ditambah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Data Gagal Ditambah!" );
        } 
    }
    
    public void ubahBarang(){
        query = "UPDATE barang SET nama_barang=?, jumlah=?, jumlah_awal=?, status=? WHERE id_barang=?";
        
        try {
            ps = koneksi.prepareStatement(query);
        ps.setString(1, nama);
        ps.setInt(2, jumlah);
        ps.setString(3, status);
        ps.setString(4, id);
        ps.executeUpdate();
        ps.close();
        JOptionPane.showMessageDialog(null, "Data Berhasil Diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Data Gagal Diubah!" );
        } 
    }
   public void Hapus(){
     query = "DELETE FROM barang WHERE id_barang=?";
        
        try {
            ps = koneksi.prepareStatement(query);
        ps.setString(1, id);
        ps.executeUpdate();
        ps.close();
        JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Data Gagal Dihapus!" );
        }   
   }
 public ResultSet tampilBarang() {
    query = "SELECT id_barang, nama_barang, jumlah, jumlah_awal, status FROM barang";
    try {
        st = koneksi.createStatement();
        rs = st.executeQuery(query);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Data Gagal Ditampilkan!");
    }
    return rs;
}


}
