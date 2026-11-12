package GameLogic;

import Square.EmptySquare;
import Square.MinedSquare;
import Square.Square;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard {

List<EmptySquare> emptySquares = new ArrayList<>();
List<MinedSquare> minedSquares = new ArrayList<>();
Square[][] gameBoard = new Square[9][9];

Random random = new Random();
private int row;
private int col;
private int randomRow;
private int randomCol;


    public void getRandomIndex(){
        randomRow = random.nextInt(9);
        randomCol = random.nextInt(9);
    }

    public void checkIfMined(){
        if (gameBoard[randomRow][randomCol] instanceof EmptySquare){
            gameBoard[randomRow][randomCol] = new MinedSquare();
        }
    }

    public void radomizSquarez(){
        for (int row = 0; row < 8; row++){
            for (int col = 0; col < 8; col++){
                gameBoard[row][col] = new EmptySquare();
            }
        }
    }

    public void buildBoard(){

    }
}
