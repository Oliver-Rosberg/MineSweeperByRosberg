package Square;

import GameLogic.PlayerService;

abstract public class Square {

    private boolean flagged;
    private boolean revealed;
    private int row;
    private int col;


    public Square(int row, int col) {
        this.row = row;
        this.col = col;
    }

    abstract void pressedSquare();


    public boolean isRevealed() {
        return revealed;
    }

    public void setRevealed(boolean revealed) {
        this.revealed = revealed;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

}