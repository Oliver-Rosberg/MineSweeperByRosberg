package GameLogic;

import Square.EmptySquare;
import Square.MinedSquare;
import Square.Square;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard {

Square[][] gameBoard = new Square[9][9];

Random random = new Random();
private int row;
private int col;
private int xMine;

public GameBoard(){
   buildBoard();
}


    public void getRandomIndex(){
        row = random.nextInt(9);
        col = random.nextInt(9);
    }

    public void checkIfMined(){
        if (gameBoard[row][col] instanceof EmptySquare){
            gameBoard[row][col] = new MinedSquare(row, col);
            xMine++;
        }
    }

    public void placeMines(){
        xMine = 0;
        do { getRandomIndex();
            checkIfMined();

        }
        while (xMine < 10);
    }

    public void radomizSquarez(){
        for (int row = 0; row < 9; row++){
            for (int col = 0; col < 9; col++){
                gameBoard[row][col] = new EmptySquare(row, col);
            }
        }
    }

    public void buildBoard(){
        radomizSquarez();
        placeMines();
    }

    public Square getSquare(int row, int col){
        return gameBoard[row][col];
    }

    public List<Square> getNearbyMines(Square square){
        List<Square> nearbyMines = new ArrayList<>();
        int row = square.getRow();
        int col = square.getCol();
        


        for (int r = row - 1; r <= row + 1; r++)
            for (int c = col - 1; c <= col + 1; c++){
                if (r >= 0 && r < gameBoard.length
                        && c >= 0 && c < gameBoard[0].length && gameBoard[r][c] instanceof MinedSquare)
              {
                    nearbyMines.add(gameBoard[r][c]);

                                    }


            }
        return nearbyMines;
    }

    public int countNearByMines(Square square){
    int nearbyMines = getNearbyMines(square).size();
    return nearbyMines;
    }

    public List<Square> getAdjacentSquares(Square square){
        List<Square> adjacentSquares = new ArrayList<>();
       int row = square.getRow();
        int col = square.getCol();

        for (int r = row - 1; r <= row + 1; r++)
            for (int c = col - 1; c <= col + 1; c++) {
                if (r == row && c == col){
                    continue;
                }
                if (r >= 0 && r < gameBoard.length && c >= 0 && c < gameBoard[0].length){
                    adjacentSquares.add(gameBoard[r][c]);
                }
            }
                return adjacentSquares;
    }
}
