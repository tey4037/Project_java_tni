package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Rent_page {

    JFrame frame = new JFrame("RENT");
    JPanel main = new JPanel();

    public Rent_page() {
        frame.setSize(640, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        main.setBackground(new Color(250,250,250));

        JLabel title = new JLabel("OUR FILM");
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);


        Font actionFont = new Font("SansSerif", Font.PLAIN, 13);
        String[] films = {
                "TEST1 — TEST",
                "TEST1 — TEST",
                "TEST1 — TEST",
                "TEST1 — TEST"
        };

        JList<String> filmList = new JList<>(films);
        filmList.setFont(new Font("SansSerif", Font.PLAIN, 14));
        filmList.setBackground(new Color(250,250,250));
        filmList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        filmList.setFixedCellHeight(36);

        filmList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                String selected = filmList.getSelectedValue();
                if (selected == null) return;

                JPanel dialogPanel = new JPanel();
                dialogPanel.setLayout(new BoxLayout(dialogPanel, BoxLayout.Y_AXIS));
                dialogPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

                JLabel info = new JLabel("<html><b>" + selected + "</b><br>Rent Status: Available</html>");
                info.setAlignmentX(Component.CENTER_ALIGNMENT);

                JButton rentBtn = new JButton("RENT");
                rentBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
                rentBtn.setFont(actionFont);

                rentBtn.addActionListener(ev -> {
                    JOptionPane.showMessageDialog(
                            frame,
                            "You rented : \n" + selected,
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    SwingUtilities.getWindowAncestor(rentBtn).dispose();
                });

                JButton buyBtn = new JButton("BUY");
                buyBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

                buyBtn.addActionListener(ev -> {
                    JOptionPane.showMessageDialog(
                            frame,
                            "You purchased:\n" + selected,
                            "Purchase Complete",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    SwingUtilities.getWindowAncestor(rentBtn).dispose();
                });


                dialogPanel.add(info);
                dialogPanel.add(Box.createVerticalStrut(10));
                dialogPanel.add(rentBtn);
                dialogPanel.add(Box.createVerticalStrut(8));
                dialogPanel.add(buyBtn);


                JOptionPane.showMessageDialog(
                        frame,
                        dialogPanel,
                        "Film Detail",
                        JOptionPane.PLAIN_MESSAGE
                );
            }
        });


        JScrollPane scroll = new JScrollPane(filmList);
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        main.add(title);
        main.add(Box.createVerticalStrut(20));
        main.add(scroll);

        frame.setContentPane(main);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Rent_page();
    }
}
