package controller;

import connection.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class SopirController {

    public void tampilData(JTable table, String cari) {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("No SIM");
        model.addColumn("No HP");

        try {

            Connection con = Koneksi.getConnection();

            String sql = "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + cari + "%");
            ps.setString(2, "%" + cari + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("no_sim"),
                    rs.getString("no_hp")
                });
            }

            table.setModel(model);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }

    public void tambah(String nama, String sim, String hp) {

        try {

            Connection con = Koneksi.getConnection();

            String sql = "INSERT INTO sopir(nama, no_sim, no_hp) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nama);
            ps.setString(2, sim);
            ps.setString(3, hp);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }

    public void edit(int id, String nama, String sim, String hp) {

        try {

            Connection con = Koneksi.getConnection();

            String sql = "UPDATE sopir SET nama=?, no_sim=?, no_hp=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nama);
            ps.setString(2, sim);
            ps.setString(3, hp);
            ps.setInt(4, id);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }

    public void hapus(int id) {

        try {

            Connection con = Koneksi.getConnection();

            String sql = "DELETE FROM sopir WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }
}