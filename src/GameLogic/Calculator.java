package GameLogic;

import Square.EmptySquare;
import Square.MinedSquare;

public class Calculator {
    private int flaggs;
    private int mines;
MinedSquare minedSquare = new MinedSquare();
EmptySquare emptySquare = new EmptySquare();


    public void calculateMines(){
        flaggs = 0;
        mines = 10;
        while (flaggs < 10)
if (emptySquare.isFlagged() == true){
    ++flaggs;
    --mines;
}
        else if (minedSquare.isFlagged() == true) {
    ++flaggs;
    --mines;
}

    }


}


