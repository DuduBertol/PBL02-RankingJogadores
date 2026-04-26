package com.example.pbl02rankingjogadores;

import com.example.pbl02rankingjogadores.PBLFiles.BinarySearchTree;
import com.example.pbl02rankingjogadores.PBLFiles.Node;
import com.example.pbl02rankingjogadores.PBLFiles.Player;
import com.example.pbl02rankingjogadores.PBLFiles.PlayersManager;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Optional;

public class TreeVisualizer extends Application {

    private BinarySearchTree bst;
    private Canvas canvas;
    private Node node;

    public TreeVisualizer(BinarySearchTree bst) {
        this.bst = bst;
    }

    public void drawTree(){
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        drawNode(gc, bst.getRoot(), (canvas.getWidth()/2), 40, (canvas.getWidth()/4), 1);
    }

    private void drawNode(GraphicsContext gc, Node node, double x, double y, double xOffset, int level){
        if (node == null){
            return;
        }
        gc.setFill(Color.DARKMAGENTA);
        gc.fillOval((x - 15), (y - 15), 15, 15);
        gc.setStroke(Color.BLACK);
        gc.strokeOval((x - 15), (y -15), 15, 15);
        gc.setFont(javafx.scene.text.Font.font("Arial", 8));
        gc.fillText(node.getPlayer().getNickname(), (x - 10), (y + 10));
        gc.fillText(String.valueOf(node.getPlayer().getRanking()), (x - 10), (y + 20));
        if (node.getLeft() != null){
            gc.strokeLine((x), (y + 15), (x - xOffset), ((y + 90) - 15));
            drawNode(gc, node.getLeft(), (x - xOffset), (y + 90), (xOffset/2), (level + 1));
        } if (node.getRight() != null) {
            gc.strokeLine((x), (y + 15), (x + xOffset), ((y + 90) - 15));
            drawNode(gc, node.getRight(), (x + xOffset), (y + 90), (xOffset/2), (level + 1));
        }
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Visualizador de Árvore Binária");

        int height = bst.getHeight();
        int canvasHeight = 100 + height * 100;
        int canvasWidth = (int) Math.pow(2, height) * 15;

        canvas = new Canvas(canvasWidth, canvasHeight);
        drawTree();

        Button btnInsert = new Button("Insert");
        Button btnSearch = new Button("Search");
        Button btnRemove = new Button("Remove");
        TextField textFieldNickname = new TextField("Type Nickname");
        TextField textFieldRanking = new TextField("Type Ranking");

        btnInsert.setOnAction(e -> {
            String nickname = textFieldNickname.getText();
            int ranking = Integer.parseInt(textFieldRanking.getText());
            Player newPlayer = new Player(nickname, ranking);
            PlayersManager.players.add(newPlayer);
            bst.insert(newPlayer);
            drawTree();
        });

        btnSearch.setOnAction(e -> {
            String nickname = textFieldNickname.getText();
            boolean found = bst.search(nickname);
            if (found == true){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Busca");
                alert.setContentText("jogador " + nickname + " encontrado");
                alert.show();
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Busca");
                alert.setContentText("nao tem nada aqui :( ");
                alert.show();
            }
        });

        btnRemove.setOnAction(e -> {
            String nickname = textFieldNickname.getText();
            boolean found = bst.search(nickname);
            if (found == true){
                bst.remove(nickname);
                drawTree();
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Busca");
                alert.setContentText("nao tem nada aqui :( ");
                alert.show();
            }
        });

        HBox hbox = new HBox(10);
        hbox.getChildren().add(btnInsert);
        hbox.getChildren().add(btnSearch);
        hbox.getChildren().add(btnRemove);
        hbox.getChildren().add(textFieldNickname);
        hbox.getChildren().add(textFieldRanking);

        VBox vbox = new VBox(10);
        vbox.getChildren().add(hbox);
        vbox.getChildren().add(canvas);

//        Group root = new Group();
//        root.getChildren().add(canvas);

        Scene scene = new Scene(vbox, canvasWidth, canvasHeight);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
