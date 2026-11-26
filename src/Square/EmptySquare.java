package Square;

import GameLogic.PlayerService;

import java.util.List;

public class EmptySquare extends Square {

    public EmptySquare(int row, int col) {
        super(row, col);
    }

    @Override
    void pressedSquare() {
        setRevealed(true);
    }

}
