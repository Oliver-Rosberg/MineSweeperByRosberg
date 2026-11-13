package GameLogic;

import Square.EmptySquare;
import Square.MinedSquare;
import Square.Square;

import java.util.Random;

public class GameBoard {

Square[][] gameBoard = new Square[9][9];

Random random = new Random();
private int row;
private int col;
private int randomRow;
private int randomCol;
private int xMine;


    public void getRandomIndex(){
        randomRow = random.nextInt(9);
        randomCol = random.nextInt(9);
    }

    public void checkIfMined(){
        if (gameBoard[randomRow][randomCol] instanceof EmptySquare){
            gameBoard[randomRow][randomCol] = new MinedSquare();
            xMine++;
        }
        else {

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
                gameBoard[row][col] = new EmptySquare();
            }
        }
    }

    public void buildBoard(){
        radomizSquarez();
        placeMines();
        countMines();

    }

    public void countMines(){
        for (int row = 0; row < 9; row++){
            for (int col = 0; col < 9; col++){
                if (gameBoard[row][col] instanceof MinedSquare){
                    System.out.println("En mina");
                }
                else {
                    System.out.println("Tom ruta");
                }
            }
        }
    }
}
