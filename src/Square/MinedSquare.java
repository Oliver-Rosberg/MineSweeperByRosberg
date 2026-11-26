package Square;

import GameLogic.PlayerService;

public class MinedSquare extends Square {

    static boolean mined;

    public MinedSquare(int row, int col) {
        super(row, col);
    }

    public void Gameover(){
        if (isRevealed() == true){
            // playerService.setGameRunning(false);
            System.out.println("GameOver");
        }
    }

    @Override
    void pressedSquare() {
        setRevealed(true);
        Gameover();
    }

    public static boolean isMined() {
        return mined;
    }

    public static void setMined(boolean mined) {
        MinedSquare.mined = mined;
    }


}

