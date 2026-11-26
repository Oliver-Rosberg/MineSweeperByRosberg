package JavaFx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;



public class GameView extends Application {

    public static void main(String[] args) {
        launch(args);
    }
private GridPane grid;
private Button[][] buttons = new Button[9][9];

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
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++){
                Button button = new Button();
                buttons[row][col] = button;
                grid.add(button, col, row);
            }

        }
    }
    public void

}
