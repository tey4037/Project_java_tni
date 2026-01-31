package ui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class page {
    private JPanel Panels;
    private JLabel userlable;
    private JLabel passlabel;
    private JTextField user;
    private JPasswordField password;
    private JButton Login;
    private JFrame frame;

    public page() {
        frame = new JFrame();
        frame.setContentPane(Panels);
        frame.setTitle("Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300,200);
        frame.setResizable(false);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);

        Login.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                while (true){
                    if (user.getText().isEmpty()|| password.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(null,"INPUT");
                        break;
                    }
                    else {
                        JOptionPane.showMessageDialog(null,"Login");
                        frame.dispose();
                        main_page main = new main_page();
                        break;
                    }
                }
            }
        });
    }

    static void main(String[] args) {
        page form = new page();
    }

}
