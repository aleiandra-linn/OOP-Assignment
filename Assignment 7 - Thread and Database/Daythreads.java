import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Daythreads extends JFrame {
    GridLayout layoutUtama;
    GridLayout layoutTombol;

    JPanel panelTombol;

    public JLabel labelUtama;
    JButton tombolsenin;
    JButton tombolselasa;
    JButton tombolrabu;
    JButton tombolkamis;
    JButton tomboljumat;
    JButton tombolsabtu;

    private final CounterKlikDAO dao;

    public Daythreads() {
        this.dao = new CounterKlikDAO();

        layoutUtama = new GridLayout(2, 1);
        layoutTombol = new GridLayout(2, 3, 8, 8);

        panelTombol = new JPanel();

        labelUtama = new JLabel("Select a Day", SwingConstants.CENTER);

        tombolsenin = new JButton("Sunday");
        tombolselasa = new JButton("Monday");
        tombolrabu = new JButton("Tuesday");
        tombolkamis = new JButton("Wednesday");
        tomboljumat = new JButton("Thursday");
        tombolsabtu = new JButton("Friday");

        ActionListener pilihHariListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton tombolDiklik = (JButton) e.getSource();
                String hari = tombolDiklik.getText();

                tombolDiklik.setEnabled(false);
                labelUtama.setText("Saving...");

                ThreadHari th = new ThreadHari(Daythreads.this, tombolDiklik, hari, dao);
                th.start();
            }
        };

        tombolsenin.addActionListener(pilihHariListener);
        tombolselasa.addActionListener(pilihHariListener);
        tombolrabu.addActionListener(pilihHariListener);
        tombolkamis.addActionListener(pilihHariListener);
        tomboljumat.addActionListener(pilihHariListener);
        tombolsabtu.addActionListener(pilihHariListener);

        panelTombol.add(tombolsenin);
        panelTombol.add(tombolselasa);
        panelTombol.add(tombolrabu);
        panelTombol.add(tombolkamis);
        panelTombol.add(tomboljumat);
        panelTombol.add(tombolsabtu);

        add(labelUtama);
        panelTombol.setLayout(layoutTombol);
        add(panelTombol);
        setLayout(layoutUtama);
        setSize(520, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Day Selection");
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Daythreads frame = new Daythreads();
            frame.setVisible(true);
        });
    }
}