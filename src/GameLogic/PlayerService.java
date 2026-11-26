package GameLogic;

import Square.EmptySquare;
import Square.MinedSquare;
import Square.Square;

import java.util.List;

public class PlayerService {

    private boolean gameRunning;
    private GameBoard gameBoard;

    public PlayerService (GameBoard gameBoard){
        this.gameBoard = gameBoard;
    }

    public boolean isGameRunning() {
        return gameRunning;
    }

    public void setGameRunning(boolean gameRunning) {
        this.gameRunning = gameRunning;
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
