/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package test_simperkas;

import kelas.Perkakas;
import kelas.transaksiPerkakas;
import java.sql.*;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;
import kelas.koneksi;

/**
 *
 * @author Nabila
 */
public class panelTransaksi extends javax.swing.JPanel {

    DefaultTableModel modelTransaksi;

    /**
     * Creates new form panelTransaksi
     */
    public panelTransaksi() {
        initComponents();

        modelTransaksi = new DefaultTableModel(new Object[]{
            "ID", "Nama Santri", "Nomor Kamar", "Nama Barang", "Jumlah", "Waktu Pinjam", "Waktu Kembali"
        }, 0);

        tableTransaksi.setModel(modelTransaksi);

        tableTransaksi.getColumnModel().getColumn(0).setMinWidth(0);
        tableTransaksi.getColumnModel().getColumn(0).setMaxWidth(0);
        tableTransaksi.getColumnModel().getColumn(0).setWidth(0);

        tampilkanData();
    }

    private void tampilkanData() {
        modelTransaksi.setRowCount(0);
        String sql
                = "SELECT t.id_peminjaman, s.nama_santri, s.nomor_kamar, "
                + "b.nama_barang, t.jumlah_pinjam, t.tanggal_pinjam, t.tanggal_kembali "
                + "FROM transaksi t "
                + "LEFT JOIN santri s ON t.id_santri = s.id_santri "
                + "LEFT JOIN barang b ON t.id_barang = b.id_barang "
                + "ORDER BY t.tanggal_pinjam DESC";

        try (Connection conn = koneksi.connect(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                modelTransaksi.addRow(new Object[]{
                    rs.getString("id_peminjaman"),
                    rs.getString("nama_santri"),
                    rs.getString("nomor_kamar"),
                    rs.getString("nama_barang"),
                    rs.getInt("jumlah_pinjam"),
                    rs.getString("tanggal_pinjam"),
                    rs.getString("tanggal_kembali")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan data: " + e.getMessage());
        }
    }

    private Perkakas ambilPerkakasByName(String namaBarang) {
        String sql = "SELECT id_barang, nama_barang, jumlah FROM barang WHERE LOWER(nama_barang)=LOWER(?)";
        try (Connection conn = koneksi.connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, namaBarang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Perkakas(rs.getString("id_barang"), rs.getString("nama_barang"), rs.getInt("jumlah"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal ambil barang: " + e.getMessage());
        }
        return null;
    }

    private Integer getOrCreateSantriId(Connection conn, String namaSantri, int nomorKamar) throws SQLException {
        // coba cari dulu
        String q = "SELECT id_santri FROM santri WHERE nama_santri = ? AND nomor_kamar = ?";
        try (PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, namaSantri);
            ps.setInt(2, nomorKamar);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_santri");
                }
            }
        }

        String insert = "INSERT INTO santri (nama_santri, nomor_kamar) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, namaSantri);
            ps.setInt(2, nomorKamar);
            int affected = ps.executeUpdate();
            if (affected > 0) {
                try (ResultSet gk = ps.getGeneratedKeys()) {
                    if (gk.next()) {
                        return gk.getInt(1);
                    }
                }
            }
        }
        return null;
    }

    private void cariData(String keyword) {
        modelTransaksi.setRowCount(0);
        String sql = "SELECT t.id_peminjaman, s.nama_santri, s.nomor_kamar, b.nama_barang, COALESCE(t.jumlah_pinjam,0) as jumlah_pinjam, t.tanggal_pinjam, t.tanggal_kembali "
                + "FROM transaksi t "
                + "LEFT JOIN santri s ON t.id_santri = s.id_santri "
                + "LEFT JOIN barang b ON t.id_barang = b.id_barang "
                + "WHERE LOWER(s.nama_santri) LIKE ? OR LOWER(CAST(s.nomor_kamar AS CHAR)) LIKE ? OR LOWER(b.nama_barang) LIKE ?";

        try (Connection conn = koneksi.connect(); PreparedStatement ps = conn.prepareStatement(sql)) {
            String q = "%" + keyword.toLowerCase() + "%";
            ps.setString(1, q);
            ps.setString(2, q);
            ps.setString(3, q);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    modelTransaksi.addRow(new Object[]{
                        rs.getString("id_peminjaman"),
                        rs.getString("nama_santri"),
                        rs.getString("nomor_kamar"),
                        rs.getString("nama_barang"),
                        rs.getInt("jumlah_pinjam"),
                        rs.getString("tanggal_pinjam"),
                        rs.getString("tanggal_kembali")
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat mencari data: " + e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    // </editor-fold>
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pTransaksi = new javax.swing.JPanel();
        lTransaksi = new javax.swing.JLabel();
        lNamaSantri = new javax.swing.JLabel();
        tNamaSantri = new javax.swing.JTextField();
        lNomorKamar = new javax.swing.JLabel();
        tNomorKamar = new javax.swing.JTextField();
        tNamaBarang = new javax.swing.JTextField();
        lNamaBarang = new javax.swing.JLabel();
        lWaktuPeminjaman = new javax.swing.JLabel();
        jdcPeminjaman = new com.toedter.calendar.JDateChooser();
        lWaktuPengembalian = new javax.swing.JLabel();
        jdcPengembalian = new com.toedter.calendar.JDateChooser();
        bResetData = new javax.swing.JButton();
        bHapus = new javax.swing.JButton();
        bUbah = new javax.swing.JButton();
        bTambah = new javax.swing.JButton();
        bCetakPDF = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableTransaksi = new javax.swing.JTable();
        bReset = new javax.swing.JButton();
        bCari = new javax.swing.JButton();
        bRefresh = new javax.swing.JButton();
        lJumlahDipinjam = new javax.swing.JLabel();
        tJumlahDipinjam = new javax.swing.JTextField();

        pTransaksi.setBackground(new java.awt.Color(0, 153, 204));

        lTransaksi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        lTransaksi.setForeground(new java.awt.Color(255, 255, 255));
        lTransaksi.setText("Peminjaman - Pengembalian Perkakas");

        javax.swing.GroupLayout pTransaksiLayout = new javax.swing.GroupLayout(pTransaksi);
        pTransaksi.setLayout(pTransaksiLayout);
        pTransaksiLayout.setHorizontalGroup(
            pTransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTransaksiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lTransaksi)
                .addContainerGap(331, Short.MAX_VALUE))
        );
        pTransaksiLayout.setVerticalGroup(
            pTransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTransaksiLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lTransaksi)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lNamaSantri.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        lNamaSantri.setText("Nama Lengkap Santri   :");

        tNamaSantri.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tNamaSantriActionPerformed(evt);
            }
        });

        lNomorKamar.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        lNomorKamar.setText("Nomor Kamar                 :");

        tNomorKamar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tNomorKamarActionPerformed(evt);
            }
        });

        tNamaBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tNamaBarangActionPerformed(evt);
            }
        });

        lNamaBarang.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        lNamaBarang.setText("Nama Barang                  :");

        lWaktuPeminjaman.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        lWaktuPeminjaman.setText("Waktu Peminjaman      :");

        lWaktuPengembalian.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        lWaktuPengembalian.setText("Waktu Pengembalian  :");

        bResetData.setBackground(new java.awt.Color(255, 0, 0));
        bResetData.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        bResetData.setForeground(new java.awt.Color(255, 255, 255));
        bResetData.setText("Reset Data");
        bResetData.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bResetData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bResetDataActionPerformed(evt);
            }
        });

        bHapus.setBackground(new java.awt.Color(255, 102, 0));
        bHapus.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        bHapus.setForeground(new java.awt.Color(255, 255, 255));
        bHapus.setText("Hapus");
        bHapus.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bHapusActionPerformed(evt);
            }
        });

        bUbah.setBackground(new java.awt.Color(0, 153, 255));
        bUbah.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        bUbah.setForeground(new java.awt.Color(255, 255, 255));
        bUbah.setText("Ubah");
        bUbah.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bUbahActionPerformed(evt);
            }
        });

        bTambah.setBackground(new java.awt.Color(0, 153, 0));
        bTambah.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        bTambah.setForeground(new java.awt.Color(255, 255, 255));
        bTambah.setText("Tambah");
        bTambah.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bTambahActionPerformed(evt);
            }
        });

        bCetakPDF.setBackground(new java.awt.Color(0, 102, 255));
        bCetakPDF.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        bCetakPDF.setForeground(new java.awt.Color(255, 255, 255));
        bCetakPDF.setText("Cetak PDF");
        bCetakPDF.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bCetakPDF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bCetakPDFActionPerformed(evt);
            }
        });

        tableTransaksi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tableTransaksi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableTransaksiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableTransaksi);

        bReset.setBackground(new java.awt.Color(255, 0, 0));
        bReset.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        bReset.setForeground(new java.awt.Color(255, 255, 255));
        bReset.setText("Reset");
        bReset.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bResetActionPerformed(evt);
            }
        });

        bCari.setBackground(new java.awt.Color(153, 153, 0));
        bCari.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        bCari.setForeground(new java.awt.Color(255, 255, 255));
        bCari.setText("Cari");
        bCari.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bCariActionPerformed(evt);
            }
        });

        bRefresh.setBackground(new java.awt.Color(255, 153, 0));
        bRefresh.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        bRefresh.setForeground(new java.awt.Color(255, 255, 255));
        bRefresh.setText("Refresh");
        bRefresh.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bRefreshActionPerformed(evt);
            }
        });

        lJumlahDipinjam.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        lJumlahDipinjam.setText("Jumlah Dipinjam   :");

        tJumlahDipinjam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tJumlahDipinjamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pTransaksi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lNomorKamar)
                            .addComponent(lNamaSantri)
                            .addComponent(lNamaBarang)
                            .addComponent(lWaktuPeminjaman))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(tNomorKamar, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jdcPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lWaktuPengembalian)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jdcPengembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(tNamaSantri)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(tNamaBarang)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lJumlahDipinjam)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(tJumlahDipinjam, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(234, 234, 234)
                        .addComponent(bTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bReset, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 575, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(bCetakPDF, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bResetData, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(bRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(bCari, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lNamaSantri)
                    .addComponent(tNamaSantri, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tNomorKamar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lNomorKamar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lNamaBarang)
                    .addComponent(tNamaBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lJumlahDipinjam)
                    .addComponent(tJumlahDipinjam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lWaktuPeminjaman)
                    .addComponent(jdcPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lWaktuPengembalian)
                    .addComponent(jdcPengembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bReset, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(bHapus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(bUbah)
                    .addComponent(bTambah))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(bCari)
                        .addComponent(bRefresh))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(bCetakPDF, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(bResetData, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(71, 71, 71))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tNamaSantriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tNamaSantriActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tNamaSantriActionPerformed

    private void tNomorKamarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tNomorKamarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tNomorKamarActionPerformed

    private void tNamaBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tNamaBarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tNamaBarangActionPerformed

    private void bResetDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bResetDataActionPerformed
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin mereset semua data?\nHanya transaksi yang sudah dikembalikan akan dihapus.",
                "Konfirmasi Reset", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try (Connection conn = koneksi.connect(); PreparedStatement ps = conn.prepareStatement("DELETE FROM transaksi WHERE tanggal_kembali IS NOT NULL")) {
            int rowsDeleted = ps.executeUpdate();
            JOptionPane.showMessageDialog(this, rowsDeleted > 0
                    ? "Berhasil mereset transaksi yang sudah dikembalikan."
                    : "Tidak ada transaksi yang sudah dikembalikan untuk dihapus.");
            tampilkanData();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat mereset data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_bResetDataActionPerformed

    private void bHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bHapusActionPerformed
        int row = tableTransaksi.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data transaksi yang ingin dihapus!");
            return;
        }

        String idTransaksi = tableTransaksi.getValueAt(row, 0).toString();
        Object tglKembali = tableTransaksi.getValueAt(row, 6);
        if (tglKembali == null || tglKembali.toString().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tidak dapat menghapus data karena barang belum dikembalikan.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this, "Hapus transaksi?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try (Connection conn = koneksi.connect(); PreparedStatement pst = conn.prepareStatement("DELETE FROM transaksi WHERE id_peminjaman=?")) {
            pst.setString(1, idTransaksi);
            int rowsDeleted = pst.executeUpdate();
            JOptionPane.showMessageDialog(this, rowsDeleted > 0 ? "Transaksi berhasil dihapus!" : "Data tidak ditemukan!");
            tampilkanData();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage());
        }
    }//GEN-LAST:event_bHapusActionPerformed

    private void bTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bTambahActionPerformed
        if (tableTransaksi.getSelectedRow() != -1) {
            JOptionPane.showMessageDialog(this, "Kosongkan pilihan tabel sebelum menambah data baru!");
            return;
        }

        String namaSantri = tNamaSantri.getText().trim();
        String nomorKamarStr = tNomorKamar.getText().trim();
        String namaBarang = tNamaBarang.getText().trim();
        String jumlahStr = tJumlahDipinjam.getText().trim();
        Date tglPinjam = jdcPeminjaman.getDate();

        if (namaSantri.isEmpty() || nomorKamarStr.isEmpty() || namaBarang.isEmpty()
                || jumlahStr.isEmpty() || tglPinjam == null) {
            JOptionPane.showMessageDialog(this, "Semua field wajib diisi!");
            return;
        }

        int nomorKamar;
        try {
            nomorKamar = Integer.parseInt(nomorKamarStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nomor kamar harus angka!");
            return;
        }

        int jumlahPinjam;
        try {
            jumlahPinjam = Integer.parseInt(jumlahStr);
            if (jumlahPinjam <= 0) {
                JOptionPane.showMessageDialog(this, "Jumlah harus angka positif!");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Jumlah harus angka!");
            return;
        }

        Perkakas barang = ambilPerkakasByName(namaBarang);
        if (barang == null) {
            JOptionPane.showMessageDialog(this, "Barang tidak ditemukan!");
            return;
        }

        if (barang.getJumlah() < jumlahPinjam) {
            JOptionPane.showMessageDialog(this, "Stok tidak cukup!");
            return;
        }

        String idTransaksi = "TR" + (System.currentTimeMillis() % 100000);
        java.sql.Date sqlTglPinjam = new java.sql.Date(tglPinjam.getTime());

        try (Connection conn = koneksi.connect()) {
            conn.setAutoCommit(false);

            try {
                Integer idSantri = getOrCreateSantriId(conn, namaSantri, nomorKamar);

                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO transaksi (id_peminjaman, id_santri, id_barang, tanggal_pinjam, tanggal_kembali, nama_barang, jumlah_pinjam) VALUES (?, ?, ?, ?, NULL, ?, ?)"
                );

                ps.setString(1, idTransaksi);
                ps.setInt(2, idSantri);
                ps.setString(3, barang.getIdBarang());
                ps.setDate(4, sqlTglPinjam);
                ps.setString(5, barang.getNamaBarang());
                ps.setInt(6, jumlahPinjam);
                ps.executeUpdate();

                PreparedStatement ps2 = conn.prepareStatement(
                        "UPDATE barang SET jumlah = jumlah - ? WHERE id_barang = ?"
                );
                ps2.setInt(1, jumlahPinjam);
                ps2.setString(2, barang.getIdBarang());
                ps2.executeUpdate();

                PreparedStatement ps3 = conn.prepareStatement(
                        "UPDATE barang SET status = CASE WHEN jumlah <= 0 THEN 'Tidak Tersedia' ELSE 'Tersedia' END WHERE id_barang = ?"
                );
                ps3.setString(1, barang.getIdBarang());
                ps3.executeUpdate();

                conn.commit();
                JOptionPane.showMessageDialog(this, "Transaksi berhasil ditambahkan!");

                tampilkanData();
                tableTransaksi.clearSelection();

            } catch (SQLException ex) {
                conn.rollback();
                JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + ex.getMessage());
            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Kesalahan DB: " + e.getMessage());
        }
    }//GEN-LAST:event_bTambahActionPerformed

    private void bCetakPDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bCetakPDFActionPerformed
        try {
            String userHome = System.getProperty("user.home");
            File defaultFile = new File(userHome + File.separator + "Downloads" + File.separator + "Laporan_SIMPERKAS.pdf");

            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Simpan Laporan PDF");
            chooser.setSelectedFile(defaultFile);
            FileNameExtensionFilter filter = new FileNameExtensionFilter("File PDF", "pdf");
            chooser.setFileFilter(filter);
            chooser.setAcceptAllFileFilterUsed(false);

            int userSelection = chooser.showSaveDialog(this);
            if (userSelection != JFileChooser.APPROVE_OPTION) {
                return;
            }

            File fileToSave = chooser.getSelectedFile();
            if (!fileToSave.getName().toLowerCase().endsWith(".pdf")) {
                fileToSave = new File(fileToSave.getParentFile(), fileToSave.getName() + ".pdf");
            }

            Rectangle ukuranF4 = new Rectangle(210 * 2.83f, 330 * 2.83f);
            Document document = new Document(ukuranF4, 36, 36, 54, 36);
            PdfWriter.getInstance(document, new FileOutputStream(fileToSave));
            document.open();

            Font fontJudul = new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD);
            Paragraph judul = new Paragraph("LAPORAN\nPEMINJAMAN DAN PENGEMBALIAN PERKAKAS\nPONDOK PESANTREN MOJOSARI", fontJudul);
            judul.setAlignment(Element.ALIGN_CENTER);
            judul.setSpacingBefore(20f);
            judul.setSpacingAfter(40f);
            document.add(judul);

            Font fontInfo = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.ITALIC, BaseColor.GRAY);
            Paragraph info = new Paragraph("Dicetak pada: "
                    + new java.text.SimpleDateFormat("dd MMMM yyyy, HH:mm:ss").format(new java.util.Date()),
                    fontInfo);
            info.setAlignment(Element.ALIGN_RIGHT);
            info.setSpacingAfter(10f);
            document.add(info);

            PdfPTable table = new PdfPTable(7);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1, 3, 2, 2, 2, 2, 2});

            Font fontHeader = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);

            String[] header = {
                "No",
                "Nama Santri",
                "Nomor Kamar",
                "Nama Barang",
                "Jumlah Dipinjam",
                "Waktu Pinjam",
                "Waktu Kembali"
            };

            for (String h : header) {
                PdfPCell cell = new PdfPCell(new Phrase(h, fontHeader));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setBackgroundColor(new BaseColor(135, 206, 250));
                cell.setPadding(8f);
                cell.setBorderColor(BaseColor.BLACK);
                table.addCell(cell);
            }

            DefaultTableModel model = (DefaultTableModel) tableTransaksi.getModel();
            Font fontIsi = new Font(Font.FontFamily.TIMES_ROMAN, 11);

            for (int i = 0; i < model.getRowCount(); i++) {

                boolean belumDikembalikan = false;
                Object tglKembali = model.getValueAt(i, 6);

                if (tglKembali == null || tglKembali.toString().isEmpty()) {
                    tglKembali = "Belum Dikembalikan";
                    belumDikembalikan = true;
                }

                PdfPCell cellNo = new PdfPCell(new Phrase(String.valueOf(i + 1), fontIsi));
                cellNo.setPadding(6f);
                if (belumDikembalikan) {
                    cellNo.setBackgroundColor(BaseColor.YELLOW);
                }
                table.addCell(cellNo);

                for (int j = 1; j <= 6; j++) {

                    Object value;

                    if (j == 6) {
                        value = tglKembali;
                    } else {
                        value = model.getValueAt(i, j);
                    }

                    PdfPCell cell = new PdfPCell(new Phrase(value != null ? value.toString() : "", fontIsi));
                    cell.setPadding(6f);

                    if (belumDikembalikan) {
                        cell.setBackgroundColor(BaseColor.YELLOW);
                    }

                    table.addCell(cell);
                }
            }

            document.add(table);
            document.add(new Paragraph("\n\n"));

            Paragraph tandaTangan = new Paragraph(
                    "Mengetahui,\nSie Perlengkapan\n\n\n\n(_____________)",
                    fontIsi
            );

            tandaTangan.setAlignment(Element.ALIGN_RIGHT);
            document.add(tandaTangan);

            document.close();

            JOptionPane.showMessageDialog(this,
                    "✅ Laporan berhasil dibuat!\nLokasi: " + fileToSave.getAbsolutePath());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Gagal membuat laporan: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_bCetakPDFActionPerformed

    private void bUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bUbahActionPerformed
        int row = tableTransaksi.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data transaksi!");
            return;
        }

        String idTransaksi = tableTransaksi.getValueAt(row, 0).toString();
        Object tglKembaliObj = tableTransaksi.getValueAt(row, 6);

        if (tglKembaliObj != null && !tglKembaliObj.toString().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Barang sudah dikembalikan!");
            return;
        }

        java.util.Date tglKembali = jdcPengembalian.getDate();
        if (tglKembali == null) {
            JOptionPane.showMessageDialog(this, "Pilih tanggal pengembalian!");
            return;
        }

        try (Connection con = koneksi.connect()) {

            PreparedStatement ps = con.prepareStatement(
                    "SELECT id_barang, jumlah_pinjam, tanggal_pinjam FROM transaksi WHERE id_peminjaman=?"
            );
            ps.setString(1, idTransaksi);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "Transaksi tidak ditemukan!");
                return;
            }

            String idBarang = rs.getString("id_barang");
            int jumlahPinjam = rs.getInt("jumlah_pinjam");
            java.sql.Date tglPinjam = rs.getDate("tanggal_pinjam");

            if (tglKembali.before(tglPinjam)) {
                JOptionPane.showMessageDialog(this, "Tanggal pengembalian tidak boleh sebelum tanggal peminjaman!");
                return;
            }

            con.setAutoCommit(false);
            try {
                PreparedStatement psUbah = con.prepareStatement(
                        "UPDATE transaksi SET tanggal_kembali=? WHERE id_peminjaman=?"
                );
                psUbah.setDate(1, new java.sql.Date(tglKembali.getTime()));
                psUbah.setString(2, idTransaksi);
                psUbah.executeUpdate();

                PreparedStatement psRestock = con.prepareStatement(
                        "UPDATE barang SET jumlah = jumlah + ? WHERE id_barang=?"
                );
                psRestock.setInt(1, jumlahPinjam);
                psRestock.setString(2, idBarang);
                psRestock.executeUpdate();

                PreparedStatement psStatus = con.prepareStatement(
                        "UPDATE barang SET status = CASE WHEN jumlah <= 0 THEN 'Tidak Tersedia' ELSE 'Tersedia' END WHERE id_barang = ?"
                );
                psStatus.setString(1, idBarang);
                psStatus.executeUpdate();

                con.commit();
                JOptionPane.showMessageDialog(this, "Barang berhasil dikembalikan!");

                tampilkanData();
                tableTransaksi.clearSelection();
                bResetActionPerformed(evt);

            } catch (SQLException ex) {
                con.rollback();
                JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + ex.getMessage());
            } finally {
                con.setAutoCommit(true);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage());
        }

    }//GEN-LAST:event_bUbahActionPerformed

    private void bResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bResetActionPerformed
        tNamaSantri.setText("");
        tNomorKamar.setText("");
        tNamaBarang.setText("");
        tJumlahDipinjam.setText("");
        jdcPeminjaman.setDate(null);
        jdcPengembalian.setDate(null);
        tableTransaksi.clearSelection();
    }//GEN-LAST:event_bResetActionPerformed

    private void bCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bCariActionPerformed
        String keyword = JOptionPane.showInputDialog(this, "Masukkan Nama Santri / Nomor Kamar / Nama Barang:");
        if (keyword != null && !keyword.trim().isEmpty()) {
            cariData(keyword.trim());
        } else {
            JOptionPane.showMessageDialog(this, "Masukkan kata kunci pencarian terlebih dahulu!");
        }
    }//GEN-LAST:event_bCariActionPerformed

    private void tableTransaksiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableTransaksiMouseClicked
        int row = tableTransaksi.getSelectedRow();
        if (row == -1) {
            return;
        }

        tNamaSantri.setText(String.valueOf(modelTransaksi.getValueAt(row, 1)));
        tNomorKamar.setText(String.valueOf(modelTransaksi.getValueAt(row, 2)));
        tNamaBarang.setText(String.valueOf(modelTransaksi.getValueAt(row, 3)));
        tJumlahDipinjam.setText(String.valueOf(modelTransaksi.getValueAt(row, 4)));

        try {
            String tglPinjam = String.valueOf(modelTransaksi.getValueAt(row, 5));
            if (tglPinjam != null && !tglPinjam.equals("null")) {
                jdcPeminjaman.setDate(java.sql.Date.valueOf(tglPinjam));
            } else {
                jdcPeminjaman.setDate(null);
            }
        } catch (Exception e) {
            jdcPeminjaman.setDate(null);
        }

        try {
            Object tglK = modelTransaksi.getValueAt(row, 6);
            if (tglK != null && !String.valueOf(tglK).equals("null")) {
                jdcPengembalian.setDate(java.sql.Date.valueOf(String.valueOf(tglK)));
            } else {
                jdcPengembalian.setDate(null);
            }
        } catch (Exception e) {
            jdcPengembalian.setDate(null);
        }
    }//GEN-LAST:event_tableTransaksiMouseClicked

    private void bRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bRefreshActionPerformed
        bResetActionPerformed(evt);
        tampilkanData();
    }//GEN-LAST:event_bRefreshActionPerformed

    private void tJumlahDipinjamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tJumlahDipinjamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tJumlahDipinjamActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bCari;
    private javax.swing.JButton bCetakPDF;
    private javax.swing.JButton bHapus;
    private javax.swing.JButton bRefresh;
    private javax.swing.JButton bReset;
    private javax.swing.JButton bResetData;
    private javax.swing.JButton bTambah;
    private javax.swing.JButton bUbah;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser jdcPeminjaman;
    private com.toedter.calendar.JDateChooser jdcPengembalian;
    private javax.swing.JLabel lJumlahDipinjam;
    private javax.swing.JLabel lNamaBarang;
    private javax.swing.JLabel lNamaSantri;
    private javax.swing.JLabel lNomorKamar;
    private javax.swing.JLabel lTransaksi;
    private javax.swing.JLabel lWaktuPeminjaman;
    private javax.swing.JLabel lWaktuPengembalian;
    private javax.swing.JPanel pTransaksi;
    private javax.swing.JTextField tJumlahDipinjam;
    private javax.swing.JTextField tNamaBarang;
    private javax.swing.JTextField tNamaSantri;
    private javax.swing.JTextField tNomorKamar;
    private javax.swing.JTable tableTransaksi;
    // End of variables declaration//GEN-END:variables
}
