package controller;

import connection.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class KendaraanController {

    public void tampilData(JTable table, String cari) {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Plat");
        model.addColumn("Jenis");
        model.addColumn("Merk");

        try {

            Connection con = Koneksi.getConnection();

            String sql = "SELECT * FROM kendaraan WHERE plat_nomor LIKE ? OR merk LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + cari + "%");
            ps.setString(2, "%" + cari + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("plat_nomor"),
                    rs.getString("jenis"),
                    rs.getString("merk")
                });
            }

            table.setModel(model);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }

    public void tambah(String plat, String jenis, String merk) {

        try {

            Connection con = Koneksi.getConnection();

            String sql = "INSERT INTO kendaraan(plat_nomor, jenis, merk) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, plat);
            ps.setString(2, jenis);
            ps.setString(3, merk);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }

    public void edit(int id, String plat, String jenis, String merk) {

        try {

            Connection con = Koneksi.getConnection();

            String sql = "UPDATE kendaraan SET plat_nomor=?, jenis=?, merk=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, plat);
            ps.setString(2, jenis);
            ps.setString(3, merk);
            ps.setInt(4, id);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }

    public void hapus(int id) {

        try {

            Connection con = Koneksi.getConnection();

            String sql = "DELETE FROM kendaraan WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }
}