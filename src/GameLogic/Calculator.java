package GameLogic;

import Square.EmptySquare;
import Square.MinedSquare;

public class Calculator {
    private int flaggs;
MinedSquare minedSquare = new MinedSquare();
EmptySquare emptySquare = new EmptySquare();


    public void calculateMines(){
        flaggs = 0;
        while (flaggs < 10)
if (emptySquare.isFlaged()){
    flaggs++;
}
        else if (minedSquare.isFlaged())
            flaggs++;
    }

}


