public class Spielstein {

    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    // Konstruktor
    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }

    // Getter / Setter
    public int getCurrentRow() {
        return currentRow;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }

    /**
     * true, wenn der nächste Schritt das Spielbrett verlassen würde
     */
    private boolean movesOut() {
        Feld f = brett.getBrett()[currentRow][currentCol];
        char d = f.getDirection();
        int dim = brett.getDim();

        return switch (d) {
            case 'U' -> currentRow == 0;
            case 'D' -> currentRow == dim - 1;
            case 'L' -> currentCol == 0;
            case 'R' -> currentCol == dim - 1;
            default -> true;
        }; // Sicherheit
    }

    /**
     * Führt maximal n Züge aus
     */
    public void go(int n) {
        if (n <= 0) {
            return;
        }

        for (int i = 0; i < n; i++) {

            Feld f = brett.getBrett()[currentRow][currentCol];

            // Wenn Feld boese ist → stehen bleiben
            if (f.isBoese()) {
                return;
            }

            // Wenn der nächste Schritt rausführen würde → stehen bleiben
            if (movesOut()) {
                return;
            }

            // Aktuelles Feld wird boese
            f.setBoese(true);

            // Bewegung gemäß direction
            switch (f.getDirection()) {
                case 'U' -> currentRow--;
                case 'D' -> currentRow++;
                case 'L' -> currentCol--;
                case 'R' -> currentCol++;
                default -> {
                    return; // unbekannte Richtung
                }
            }
        }
    }
}
    
       
                
  