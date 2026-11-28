package JavaFx;

import GameLogic.GameBoard;
import GameLogic.PlayerService;
import Square.Square;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import Square.MinedSquare;
import Square.EmptySquare;



public class GameView extends Application {

    public static void main(String[] args) {
        launch(args);
    }
private GridPane grid;
private Button[][] buttons = new Button[9][9];
GameBoard gameBoard = new GameBoard();
PlayerService playerService = new PlayerService(gameBoard);

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Mine Sweeper");
        grid = new GridPane();
        buildGrid();
        Scene scene = new Scene(grid, 800,600);
        primaryStage.setScene(scene);
        primaryStage.show();


    }

    public void buildGrid(){
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++){
                Button button = new Button();
                final int finalRow = row;
                final int finalCol = col;
                buttons[row][col] = button;
                button.setOnAction(actionEvent -> {
                    System.out.println("Klick");
                    playerService.reveal(finalRow, finalCol);
                    updateView();
                });
                grid.add(button, col, row);

            }

        }
    }

    public void updateView(){
        for (int row = 0; row < 9; row++){
            for (int col = 0; col < 9; col++){
                Square square = gameBoard.getSquare(row, col);
                if (square.isRevealed()){
                    Button button = buttons[row][col];
                    button.setDisable(true);
                    if (square instanceof MinedSquare){
                        button.setText("X");
                        button.setStyle("-fx-background-color: white; -fx-text-fill: red");

                    }
                    else if (square instanceof EmptySquare){
                        int mines = gameBoard.countNearByMines(square);
                        if (mines > 0) {
                            button.setText(String.valueOf(mines));
                            button.setStyle("-fx-background-color: white; -fx-text-fill: blue");
                        }
                        else {
                            button.setText("");
                            button.setStyle("-fx-background-color: white");
                        }
                    }
                }
            }
        }
    }

}
