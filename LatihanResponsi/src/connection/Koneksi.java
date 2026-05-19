package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {

    private static Connection koneksi;

    public static Connection getConnection() {

        if (koneksi == null) {

            try {

                String url = "jdbc:mysql://localhost:3306/transportasi_db";
                String user = "root";
                String pass = "";

                Class.forName("com.mysql.cj.jdbc.Driver");

                koneksi = DriverManager.getConnection(url, user, pass);

                System.out.println("Koneksi Berhasil");

            } catch (ClassNotFoundException | SQLException e) {

                System.out.println("Koneksi Gagal");
                System.out.println(e.getMessage());

            }
        }

        return koneksi;
    }
}