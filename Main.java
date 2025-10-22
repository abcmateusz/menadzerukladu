import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public Main() {
        super("Logowanie Użytkownika");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 300);
        setLayout(new BorderLayout(10, 10));

        JPanel panelGorny = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelGorny.setBackground(new Color(173, 216, 230));
        panelGorny.add(new JLabel("Panel Logowania"));
        add(panelGorny, BorderLayout.NORTH);

        JPanel panelDolny = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelDolny.add(new JButton("Zaloguj"));
        panelDolny.add(new JButton("Anuluj"));
        add(panelDolny, BorderLayout.SOUTH);

        JTextArea poleTekstowe = new JTextArea("Wpisz tutaj dane logowania...");
        add(poleTekstowe, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }
}
