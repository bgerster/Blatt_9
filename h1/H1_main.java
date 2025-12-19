public class H1_main {
   public static void main(String[] args) {
        // Mini-Test passend zu dem Beispielprinzip (du kannst hier dein Startmuster setzen)
        Cell[] aliveCells = new Cell[] {
                new Cell(0, 4),
                new Cell(1, 1),
                new Cell(2, 2),
                new Cell(2, 3),
                new Cell(3, 1),
                new Cell(3, 2)
        };

        Grid grid = new Grid(aliveCells, 5, 5);

        System.out.println("Start:");
        System.out.println(grid.toDisplayString());

        grid.computeGeneration(1);
        System.out.println("\nGen 1:");
        System.out.println(grid.toDisplayString());

        grid.computeGeneration(1);
        System.out.println("\nGen 2:");
        System.out.println(grid.toDisplayString());
    }
}
