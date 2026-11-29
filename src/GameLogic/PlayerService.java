package GameLogic;

import Square.EmptySquare;
import Square.MinedSquare;
import Square.Square;

import java.util.List;

public class PlayerService {

    private boolean gameRunning = true;
    private boolean gameWon = false;
    private GameBoard gameBoard;
    private int mines = 10;
    private boolean firstKlick = true;


    public PlayerService (GameBoard gameBoard){
        this.gameBoard = gameBoard;
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }

    public boolean isGameWon() {
        return gameWon;
    }

    public int getMines() {
        return mines;
    }

    public boolean isGameRunning() {
        return gameRunning;
    }

    public void setGameRunning(boolean gameRunning) {
        this.gameRunning = gameRunning;
    }

    public void startGame(){
        this.gameBoard = new GameBoard();
        this.mines = 10;
        this.gameWon = false;
        this.firstKlick = true;
        this.gameRunning = true;
    }

    public void checkIfWon(){
        for (int row = 0; row < 9; row++){
            for (int col = 0; col < 9; col++){
                Square currentSquare = gameBoard.getSquare(row, col);
                if (!(currentSquare instanceof MinedSquare) && !currentSquare.isRevealed()){
                 return;
                }

            }
        }
        gameWon = true;
        gameRunning = false;
    }

    //Högerklick
    public void flaggSquare(int row, int col){
        Square square = gameBoard.getSquare(row, col);
        flaggSquare(square);

    }

    public void flaggSquare(Square square){
        if (!isGameRunning() || square.isRevealed()){
            return;
        }
        if (square.isFlagged()){
            square.setFlagged(false);
            mines++;
        }
        else {
            square.setFlagged(true);
            mines--;
        }
    }

    //Vänsterklick
    public void reveal(int row, int col){
        Square square = gameBoard.getSquare(row, col);

        if (firstKlick){
            while (square instanceof MinedSquare){
                startGame();
                square = gameBoard.getSquare(row, col);
            }
            firstKlick = false;
        }
        reveal(square);
    }

    public void reveal(Square square) {
if (!isGameRunning()){
    return;
}
        if (square.isRevealed() || square.isFlagged()) {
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

        square.setRevealed(true);
        if (gameBoard.countNearByMines(square) == 0) {
            List<Square> adjacentSquares =
                    gameBoard.getAdjacentSquares(square);
            for (Square adjacent : adjacentSquares) {
                reveal(adjacent);
            }
        }
        checkIfWon();
    }
}
