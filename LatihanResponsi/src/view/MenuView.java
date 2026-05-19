package view;

import javax.swing.*;

public class MenuView extends JFrame {

    public MenuView(String username) {

        setTitle("Menu");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lbl = new JLabel("Selamat Datang, " + username + "!");
        lbl.setBounds(100, 30, 250, 30);

        JButton btnKendaraan = new JButton("Data Kendaraan");
        JButton btnSopir = new JButton("Data Sopir");
        JButton btnLogout = new JButton("Logout");

        btnKendaraan.setBounds(100, 80, 180, 30);
        btnSopir.setBounds(100, 130, 180, 30);
        btnLogout.setBounds(100, 180, 180, 30);

        add(lbl);
        add(btnKendaraan);
        add(btnSopir);
        add(btnLogout);

        btnKendaraan.addActionListener(e -> new KendaraanView());
        btnSopir.addActionListener(e -> new SopirView());

        btnLogout.addActionListener(e -> {
            new LoginView();
            dispose();
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}