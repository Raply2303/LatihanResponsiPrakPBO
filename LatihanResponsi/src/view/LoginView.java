package view;

import controller.LoginController;
import javax.swing.*;

public class LoginView extends JFrame {

    JTextField tfUser = new JTextField();
    JPasswordField tfPass = new JPasswordField();
    JButton btnLogin = new JButton("Login");

    LoginController controller = new LoginController();

    public LoginView() {

        setTitle("Login");
        setSize(300, 200);
        setLayout(null);
        setLocationRelativeTo(null);

        add(new JLabel("Username")).setBounds(20, 20, 80, 25);
        add(tfUser).setBounds(100, 20, 150, 25);

        add(new JLabel("Password")).setBounds(20, 60, 80, 25);
        add(tfPass).setBounds(100, 60, 150, 25);

        add(btnLogin).setBounds(100, 100, 100, 30);

        btnLogin.addActionListener(e -> login());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void login() {

        String user = tfUser.getText();
        String pass = String.valueOf(tfPass.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Field tidak boleh kosong");
            return;
        }

        boolean cek = controller.login(user, pass);

        if (cek) {
            JOptionPane.showMessageDialog(this, "Login Berhasil");

            new MenuView(user);

            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username / Password Salah");
        }
    }
}