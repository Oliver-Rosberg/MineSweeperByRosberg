package Square;

public class MinedSquare extends Square {

    static boolean mined;

    public void Gameover(){
        if (isPressed() == true){
            playerService.setGameRunning(false);
            System.out.println("GameOver");
        }
    }

    @Override
    void pressedSquare() {
        setPressed(true);
        Gameover();
    }
}

