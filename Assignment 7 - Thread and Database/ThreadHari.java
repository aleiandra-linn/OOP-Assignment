public class ThreadHari extends Thread {
    private Daythreads f;
    private String namaHari;

    public ThreadHari(Daythreads f, String namaHari) {
        this.f = f;
        this.namaHari = namaHari;
    }

    @Override
    public void run() {
        try {
            f.labelUtama.setText("Memproses: " + namaHari + "...");
            Thread.sleep(700);
            f.labelUtama.setText("Day selected: " + namaHari);
        } catch (InterruptedException ex) {
            f.labelUtama.setText("Proses dibatalkan");
        }
    }
}
