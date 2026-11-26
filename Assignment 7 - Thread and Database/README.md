# Assignment 7 - Thread and Database

## Program Preview
![GUI Application with Thread Preview](/ss/preview.png)

## Implementation Explanation

Below is the breakdown of the requirements implemented across `Koneksi.java`, `CounterKlikDAO.java`, `ThreadHari.java`, `Daythreads.java`, and `TesKoneksi.java`:

- **Database & Connector/J Setup**
  - **Explanation:** Downloads the MySQL Connector/J `.jar` library into the project, adds it to **Referenced Libraries** under **JAVA PROJECTS** in VS Code (or passes it with `-cp`), and opens a JDBC connection to the `latihan_java` database.
  - **Code Implementation:**
    - `Koneksi.java`: Lines 6–8 (declaring database `URL`, `USER`, and `PASSWORD` for `latihan_java`) and lines 10–12 (`getConnection()` calling `DriverManager.getConnection(...)`).
    - `TesKoneksi.java`: Lines 7–19 (standalone connection check running a `SELECT` query via `Koneksi.getConnection()`, `PreparedStatement`, and `ResultSet`).
  ![Database Connection Setup](/ss/1.png)
  ![Standalone Connection Test](/ss/2.png)

- **CRUD with DAO (`Connection`, `PreparedStatement`, `Transaction`, `ResultSet`)**
  - **Explanation:** Encapsulates database operations inside `CounterKlikDAO.java` using `Connection`, `PreparedStatement`, manual transaction control (`setAutoCommit(false)`, `commit()`, `rollback()`), and `ResultSet`.
  - **Code Implementation:**
    - `insert(...)` (Lines 11–36): Opens a `Connection`, sets `setAutoCommit(false)`, executes a parameterized `INSERT` via `PreparedStatement`, reads the generated key from `ResultSet` (`getGeneratedKeys()`), commits on success, or rolls back on `SQLException`.
    - `findAll()` (Lines 39–55): Executes a `SELECT` query on `log_hari` using `PreparedStatement` and reads rows (`id`, `nama_hari`, `jumlah_klik`) through `ResultSet.next()`.
    - `updateJumlahKlik(...)` (Lines 58–75) & `deleteById(...)` (Lines 78–94): Run parameterized `UPDATE` and `DELETE` statements inside explicit `commit()` and `rollback()` transaction blocks.
  ![DAO Create and Transaction](/ss/3.png)
  ![DAO Read, Update, and Delete](/ss/4.png)

- **Thread Pattern: `DB on a thread > invokeLater > UI/GUI`**
  - **Explanation:** Runs database operations on a background thread (`ThreadHari`) off the Swing Event Dispatch Thread (EDT) and updates the UI back on the EDT through `SwingUtilities.invokeLater(...)`.
  - **Code Implementation:**
    - `ThreadHari.java`: Lines 5–16 (extending `Thread` and storing references to `Daythreads`, `JButton`, `namaHari`, and `CounterKlikDAO`) and lines 19–57 (`run()` executing `dao.insert`, `dao.updateJumlahKlik`, `dao.findAll`, and `dao.deleteById` on the background thread, then updating `frame.labelUtama` and `tombolDiklik` inside `SwingUtilities.invokeLater(...)`).
  ![Background Thread and invokeLater](/ss/5.png)

- **GUI Event Handling (`Click Handler > Disable Button > Show Label "Saving..."`)**
  - **Explanation:** Handles day button clicks in `Daythreads.java` by disabling the clicked button, setting the label text to `"Saving..."`, and starting `ThreadHari`.
  - **Code Implementation:**
    - `Daythreads.java`: Lines 39–50 (`pilihHariListener` `ActionListener` reading `e.getSource()` and `getText()`, calling `tombolDiklik.setEnabled(false)`, setting `labelUtama.setText("Saving...")`, and calling `th.start()`), lines 52–57 (attaching the listener to the day buttons), and lines 73–78 (`main` launching the frame via `SwingUtilities.invokeLater(...)`).
  ### GUI Click Event and Thread Execution
  | Click Handler & Button State | Saving Label & Result |
  | :---: | :---: |
  | ![Click Handler Code](/ss/6.png) | ![Saving Label State](/ss/7.png) |
```