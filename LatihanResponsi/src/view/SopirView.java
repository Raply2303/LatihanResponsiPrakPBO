package view;

import controller.SopirController;
import javax.swing.*;
import java.awt.event.*;

public class SopirView extends JFrame {

    JTextField tfId = new JTextField();
    JTextField tfNama = new JTextField();
    JTextField tfSim = new JTextField();
    JTextField tfHp = new JTextField();
    JTextField tfCari = new JTextField();

    JButton btnTambah = new JButton("Tambah");
    JButton btnEdit = new JButton("Edit");
    JButton btnHapus = new JButton("Hapus");
    JButton btnCari = new JButton("Cari");
    JButton btnKembali = new JButton("Kembali");

    JTable table = new JTable();

    SopirController controller = new SopirController();

    public SopirView() {

        setTitle("Data Sopir");
        setSize(700, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("ID");
        JLabel l2 = new JLabel("Nama");
        JLabel l3 = new JLabel("No SIM");
        JLabel l4 = new JLabel("No HP");

        l1.setBounds(20, 20, 100, 25);
        l2.setBounds(20, 60, 100, 25);
        l3.setBounds(20, 100, 100, 25);
        l4.setBounds(20, 140, 100, 25);

        tfId.setBounds(120, 20, 200, 25);
        tfNama.setBounds(120, 60, 200, 25);
        tfSim.setBounds(120, 100, 200, 25);
        tfHp.setBounds(120, 140, 200, 25);

        btnTambah.setBounds(20, 400, 100, 30);
        btnEdit.setBounds(140, 400, 100, 30);
        btnHapus.setBounds(260, 400, 100, 30);
        btnKembali.setBounds(380, 400, 100, 30);
        
        tfCari.setBounds(420, 20, 150, 25);
        btnCari.setBounds(580, 20, 80, 25);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 200, 640, 180);

        add(l1);
        add(l2);
        add(l3);
        add(l4);

        add(tfId);
        add(tfNama);
        add(tfSim);
        add(tfHp);

        add(btnTambah);
        add(btnEdit);
        add(btnHapus);

        add(tfCari);
        add(btnCari);

        add(btnKembali);

        add(sp);

        tampilData();

        btnTambah.addActionListener(e -> tambahData());
        btnEdit.addActionListener(e -> editData());
        btnHapus.addActionListener(e -> hapusData());

        btnCari.addActionListener(e -> {
            controller.tampilData(table, tfCari.getText());
        });

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                int row = table.getSelectedRow();

                tfId.setText(table.getValueAt(row, 0).toString());
                tfNama.setText(table.getValueAt(row, 1).toString());
                tfSim.setText(table.getValueAt(row, 2).toString());
                tfHp.setText(table.getValueAt(row, 3).toString());
            }
        });

        btnKembali.addActionListener(e -> {
            new MenuView("admin");
            dispose();
        });

        setVisible(true);
    }

    private void tampilData() {
        controller.tampilData(table, "");
    }

    private void tambahData() {

        controller.tambah(
                tfNama.getText(),
                tfSim.getText(),
                tfHp.getText()
        );

        tampilData();
        clear();
    }

    private void editData() {

        controller.edit(
                Integer.parseInt(tfId.getText()),
                tfNama.getText(),
                tfSim.getText(),
                tfHp.getText()
        );

        tampilData();
        clear();
    }

    private void hapusData() {

        controller.hapus(
                Integer.parseInt(tfId.getText())
        );

        tampilData();
        clear();
    }

    private void clear() {
        tfId.setText("");
        tfNama.setText("");
        tfSim.setText("");
        tfHp.setText("");
    }
}
