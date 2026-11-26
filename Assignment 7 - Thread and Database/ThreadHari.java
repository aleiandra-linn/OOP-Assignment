import javax.swing.JButton;
import javax.swing.SwingUtilities;
import java.util.List;

public class ThreadHari extends Thread {
    private final Daythreads frame;
    private final JButton tombolDiklik;
    private final String namaHari;
    private final CounterKlikDAO dao;

    public ThreadHari(Daythreads frame, JButton tombolDiklik, String namaHari, CounterKlikDAO dao) {
        this.frame = frame;
        this.tombolDiklik = tombolDiklik;
        this.namaHari = namaHari;
        this.dao = dao;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(500);

            // 1. Create
            int insertedId = dao.insert(namaHari, 1);

            // 2. Update
            if (insertedId > 0) {
                dao.updateJumlahKlik(insertedId, 2);
            }

            // 3. Read
            List<String> data = dao.findAll();

            // 4. Delete baris uji (hapus baris ini jika ingin data tetap tersimpan di tabel log_hari)
            if (insertedId > 0) {
                dao.deleteById(insertedId);
            }

            String hasilText = "Saved (" + namaHari + ") | Total records: " + data.size();

            SwingUtilities.invokeLater(() -> {
                frame.labelUtama.setText(hasilText);
                tombolDiklik.setEnabled(true);
            });
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            SwingUtilities.invokeLater(() -> {
                frame.labelUtama.setText("Proses dibatalkan");
                tombolDiklik.setEnabled(true);
            });
        } catch (Exception ex) {
            SwingUtilities.invokeLater(() -> {
                frame.labelUtama.setText("Error: " + ex.getMessage());
                tombolDiklik.setEnabled(true);
            });
        }
    }
}