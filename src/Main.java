import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Main extends Application {

    private boolean xTurn = true;
    private Button[] cells = new Button[9];
    private Label messageLabel;


    public void start(Stage stage) {
        // Message label
        messageLabel = new Label("Player X's turn");
        messageLabel.setTextFill(Color.CYAN);
        messageLabel.setFont(Font.font("Orbitron", 24));
        DropShadow msgGlow = new DropShadow(18, Color.CYAN);
        messageLabel.setEffect(msgGlow);

        // Board grid
        GridPane board = new GridPane();
        board.setHgap(5);
        board.setVgap(5);
        board.setAlignment(Pos.CENTER);
        board.setStyle("-fx-background-color: #050505; " +
                "-fx-padding: 6; " +
                "-fx-background-radius: 12;");

        for (int i = 0; i < 9; i++) {
            Button cell = new Button();
            cell.setPrefSize(90, 90);
            cell.setFont(Font.font("Orbitron", 40));
            cell.setStyle("-fx-background-color: #111;" +
                    " -fx-text-fill: #00ffea; " +
                    "-fx-background-radius: 10;");
            DropShadow cellGlow = new DropShadow(18, Color.web("#00ffff"));
            cell.setEffect(cellGlow);

            int index = i;
            cell.setOnAction(e -> handleMove(index));

            // Hover effect: glow, scale, and lighter background
            cell.setOnMouseEntered(e -> {
                cell.setScaleX(1.07);
                cell.setScaleY(1.07);
                cellGlow.setRadius(25);
                cell.setStyle("-fx-background-color: #222; " +
                        "-fx-text-fill: #00ffea; " +
                        "-fx-background-radius: 10;");
            });
            cell.setOnMouseExited(e -> {
                cell.setScaleX(1.0);
                cell.setScaleY(1.0);
                cellGlow.setRadius(18);
                cell.setStyle("-fx-background-color: #111; " +
                        "-fx-text-fill: #00ffea; " +
                        "-fx-background-radius: 10;");
            });

            cells[i] = cell;
            board.add(cell, i % 3, i / 3);
        }

        // Reset button
        Button reset = new Button("Reset Game");
        reset.setFont(Font.font("Orbitron", 18));
        reset.setStyle("-fx-background-color: linear-gradient(#00ffea, #00b3ff); " +
                "-fx-text-fill: #050505; " +
                "-fx-background-radius: 10;");
        DropShadow resetGlow = new DropShadow(18, Color.CYAN);
        reset.setEffect(resetGlow);
        reset.setOnAction(e -> resetGame());

        reset.setOnMouseEntered(e -> {
            reset.setScaleX(1.07);
            reset.setScaleY(1.07);
            resetGlow.setRadius(25);
        });
        reset.setOnMouseExited(e -> {
            reset.setScaleX(1.0);
            reset.setScaleY(1.0);
            resetGlow.setRadius(18);
        });

        VBox root = new VBox(20, messageLabel, board, reset);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #050505; -fx-padding: 20;");

        Scene scene = new Scene(root, 800, 1000);
        stage.setTitle("Tic Tac Toe");
        stage.setScene(scene);
        stage.show();
    }

    // --- Empty stubs ---
    private void handleMove(int index)
    {
        if(xTurn)
        {
            cells[index].setText("X");
            cells[index].setDisable(true);
            xTurn = false;
            if(checkWin(index, "X"))
            {
                handleWin("X");
            }
            else
            {
                messageLabel.setText("Player O's Turn");
            }
        }
        else
        {
            cells[index].setText("O");
            cells[index].setDisable(true);
            xTurn = true;
            if(checkWin(index, "O"))
            {
                handleWin("O");
            }
            else
            {
                messageLabel.setText("Player X's Turn");
            }
        }
        if(isDraw())
        {
            messageLabel.setText("Tie! Reset to play again.");
        }
    }
    private void resetGame()
    {
        for(Button cell : cells)
        {
            cell.setText("");
            cell.setDisable(false);
        }
        xTurn = true;
        messageLabel.setText("Player X's Turn");
    }

    private boolean checkWin(int index, String player)
    {
        int size = 3;
        int row = index / size;
        int col = index % size;
        String[][] board = new String[size][size];
        for (int i = 0; i < size * size; i++) {
            board[i / size][i % size] = cells[i].getText();
        }

        boolean win = true;
        for(int i = 0; i < size; i++)
        {
            if(!board[row][i].equals(player))
            {
                win = false;
                break;
            }
        }
        if(win) return true;

        win = true;
        for(int i = 0; i < size; i++)
        {
            if(!board[i][col].equals(player))
            {
                win = false;
                break;
            }
        }
        if(win) return true;

        win = true;
        if(row == col)
        {
            for (int i = 0; i < size; i++)
            {
                if(!board[i][i].equals(player))
                {
                    win = false;
                    break;
                }
            }
            if(win) return true;
        }

        win = true;
        if(row + col == size-1)
        {
            for(int i = 0; i < size; i++)
            {
                if(!board[i][size-1-i].equals(player))
                {
                    win = false;
                    break;
                }
            }
            if(win) return true;
        }
        return false;
    }
    private void handleWin(String winner)
    {
        messageLabel.setText("Player " + winner + " wins!");
        for(Button cell : cells)
        {
            cell.setDisable(true);
        }
    }
    private boolean isDraw()
    {
        for(Button cell : cells)
        {
            if(cell.getText().isEmpty())
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
