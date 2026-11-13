package Square;

import GameLogic.PlayerService;

abstract public class Square {


    private boolean pressed = false;
    private boolean flagged;
    private boolean revealed;
    private int number;

    PlayerService playerService = new PlayerService();

abstract void pressedSquare();


    public boolean isRevealed() {
        return revealed;
    }

    public void setRevealed(boolean revealed) {
        this.revealed = revealed;
    }

    public boolean isPressed() {
        return pressed;
    }

    public void setPressed(boolean pressed) {
        this.pressed = pressed;
    }

    public boolean isFlaged() {
        return flagged;
    }

    public void setFlaged(boolean flaged) {
        this.flagged = flaged;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

}
