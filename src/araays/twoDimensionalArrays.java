package araays;

public class twoDimensionalArrays {
    public static void main(String[] args) {

        char[][] tictactoe = {
                {'X', 'O', ' '},
                {'O', 'X', 'X'},
                {'O', ' ', 'X'},
        };

        char centre = tictactoe[1][1];
        System.out.println("the centre elenment is " + centre);

        tictactoe[0][2] = 'O';
        tictactoe[2][1] = 'O';

        System.out.println("\nPrinting full board");

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(tictactoe[row][col] + " ");
            }
            System.out.println();
        }


    }
}
