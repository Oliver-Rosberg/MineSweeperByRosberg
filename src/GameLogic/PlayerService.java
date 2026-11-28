package GameLogic;

import Square.EmptySquare;
import Square.MinedSquare;
import Square.Square;

import java.util.List;

public class PlayerService {

    private boolean gameRunning = true;
    private GameBoard gameBoard;
    private int flaggs;
    private int mines;

    public PlayerService (GameBoard gameBoard){
        this.gameBoard = gameBoard;
    }

    public boolean isGameRunning() {
        return gameRunning;
    }

    public void setGameRunning(boolean gameRunning) {
        this.gameRunning = gameRunning;
    }


    private int calculateMines(Square square){
        flaggs = 0;
        mines = 10;
        while (flaggs < 10)
            if (square.isFlagged() == true){
                ++flaggs;
                --mines;

            }
        return mines;
    }

    //Högerklick
    public void flaggSquare(int row, int col){
        Square square = gameBoard.getSquare(row, col);
        flaggSquare(square);
    }

    public void flaggSquare(Square square){
        if (square.isFlagged() || square.isRevealed()){
            return;
        }
        else {
            square.setFlagged(true);
        }
    }
    //Vänsterklick
    public void reveal(int row, int col){
        Square square = gameBoard.getSquare(row, col);
        reveal(square);
    }

    public void reveal(Square square) {
if (!isGameRunning()){
    return;
}
        if (square instanceof MinedSquare){
            square.setRevealed(true);
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    Square currentSquare = gameBoard.getSquare(row, col);
                    if (currentSquare instanceof MinedSquare) {
                        currentSquare.setRevealed(true);
                    }
                }
            }
            setGameRunning(false);
        return;
        }

        if (square.isRevealed() || square.isFlagged()) {
            return;
        }

        square.setRevealed(true);
        if (gameBoard.countNearByMines(square) == 0) {
            List<Square> adjacentSquares =
                    gameBoard.getAdjacentSquares(square);
            for (Square adjacent : adjacentSquares) {
                reveal(adjacent);
            }
        }
    }
}
