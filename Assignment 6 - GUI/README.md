# Assignment 6 - GUI
## Program Preview
![GUI Application Preview](photo/preview.png)

## GUI Component Explanation

Below is the detailed breakdown of the GUI components implemented in the `ClickerDay.java` file:

* **Top-Level Container**
  * **Explanation:** The primary standalone window container where all other GUI components are placed.
  * **Code Implementation:** Line 7 (declaring the class extending `JFrame`) and lines 48–51 (configuring the window size, default close operation, title, and relative location).
  ![Declaring JFrame](photo/frame6.png)
  ![Configuring the Frame library method](photo/frame48.png)

* **2 Layouts (Layout Managers)**
  * **Explanation:** Objects that manage the positioning and arrangement of components within a container. This program utilizes two `GridLayout` instances.
  * **Code Implementation:** 
    * `layoutUtama`: Line 8 (declaration) and Line 18 (`new GridLayout(2, 1)` to arrange the layout vertically into 2 rows).
    * `layoutTombol`: Line 9 (declaration) and Line 19 (`new GridLayout(2, 3, 8, 8)` to arrange the buttons in a 2-row, 3-column grid with an 8-pixel gap).
    ![Layout declaration using GridLayout](photo/grid8.png)
    ![Arrange the size of the grid](photo/grid9.png)

* **Intermediate Container**
  * **Explanation:** An intermediate holding container used to group multiple components together for organized layout management before adding them to the main container.
  * **Code Implementation:** Line 11 (`JPanel panelTombol;`) and Line 21 (`panelTombol = new JPanel();`).
  ### Deklarasi dan Inisialisasi Intermediate Component (`JPanel`)
  | Deklarasi Komponen | Inisialisasi Komponen |
  | :---: | :---: |
  | ![Deklarasi Panel](photo/deklarpanel.png) | ![Inisialisasi Panel](photo/initpanel.png) |

* **Atomic Component**
  * **Explanation:** Basic user interface components that directly interact with users or display specific information.
  * **Code Implementation:** 
    * `JLabel`: Line 13 (`labelUtama`) and Line 23 (initializing the text "PILIH HARI").
    * `JButton`: Lines 14–19 (declaring `tombolsenin` through `tombolsabtu`) and lines 25–30 (initializing the day button texts).
    ![Declaring and initializing atomic component](photo/deklarasi.png)
    ![Declaring and initializing atomic component](photo/inisial.png)