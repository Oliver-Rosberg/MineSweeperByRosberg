package JavaFx;

import GameLogic.GameBoard;
import GameLogic.PlayerService;
import Square.Square;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import Square.MinedSquare;
import Square.EmptySquare;



public class GameView extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    private GridPane grid;
    private HBox hBox;
    private VBox root;
    private Button mineCount;
    private Button[][] buttons = new Button[9][9];
    GameBoard gameBoard = new GameBoard();
    PlayerService playerService = new PlayerService(gameBoard);

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Mine Sweeper");
        hBox = new HBox(50);
        grid = new GridPane();
        grid.setHgap(2);
        grid.setVgap(2);
        menu();
        buildGrid();
        root = new VBox(10);
        root.getChildren().addAll(hBox, grid);
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();


    }


    public void menu() {
        Button startButton = new Button("Start");
        mineCount = new Button();

        startButton.setOnAction(actionEvent -> {
            playerService.startGame();
            updateView();
        });
        mineCount.setText(String.valueOf(playerService.getMines()) + " minor");
        hBox.getChildren().addAll(startButton, mineCount);

    }

    public void buildGrid() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                Button button = new Button();
                button.setPrefSize(40, 40);
                button.setMinSize(40, 40);
                button.setMaxSize(40, 40);
                final int finalRow = row;
                final int finalCol = col;
                buttons[row][col] = button;
                button.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        playerService.reveal(finalRow, finalCol);
                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        playerService.flaggSquare(finalRow, finalCol);
                    }
                    updateView();
                });
                grid.add(button, col, row);

            }

        }
    }

    public void updateView() {
        if (playerService.isGameWon()){
            mineCount.setText("Du har vunnit");
            mineCount.setStyle("-fx-background-color: green; -fx-text-fill: white");
        }
        else {
            mineCount.setText(String.valueOf(playerService.getMines()) + " minor");
            mineCount.setStyle("");
        }
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                Square square = playerService.getGameBoard().getSquare(row, col);
                Button button = buttons[row][col];
                if (square.isRevealed()) {
                    button.setDisable(true);
                    if (square instanceof MinedSquare) {
                        button.setText("X");
                        button.setStyle("-fx-background-color: red; -fx-text-fill: black");
                        mineCount.setText("Game Over");
                        mineCount.setStyle("-fx-background-color: red; -fx-text-fill: white");

                    } else if (square instanceof EmptySquare) {
                        int mines = playerService.getGameBoard().countNearByMines(square);
                        if (mines > 0) {
                            button.setText(String.valueOf(mines));
                            button.setStyle("-fx-background-color: blue; -fx-text-fill: white");
                        } else {
                            button.setText("");
                            button.setStyle("-fx-background-color: blue");
                        }
                    }
                } else if (square.isFlagged()) {
                    button.setDisable(false);
                    button.setText("<|");
                    button.setStyle("-fx-background-color: green; -fx-text-fill: black");

                } else {
                    button.setDisable(false);
                    button.setText("");
                    button.setStyle("");

                }
            }
        }
    }

}