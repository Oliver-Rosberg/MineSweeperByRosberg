package Square;

import GameLogic.PlayerService;

public class MinedSquare extends Square {


    static boolean mined;

    public MinedSquare(int row, int col) {
        super(row, col);
    }


    @Override
    void pressedSquare() {
        setRevealed(true);
        System.out.println("GameOver");
    }

    public static boolean isMined() {
        return mined;
    }

    public static void setMined(boolean mined) {
        MinedSquare.mined = mined;
    }


}

