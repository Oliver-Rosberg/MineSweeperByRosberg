package Square;

import GameLogic.PlayerService;

public class EmptySquare extends Square {

    @Override
    void pressedSquare() {
        setPressed(true);
    }
}
