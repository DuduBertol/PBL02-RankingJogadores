package com.example.pbl02rankingjogadores;

import com.example.pbl02rankingjogadores.PBLFiles.BinarySearchTree;
import com.example.pbl02rankingjogadores.PBLFiles.CSVReader;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class HelloController {
    private TreeVisualizer visualizer = null;
    BinarySearchTree bst = new BinarySearchTree();

    @FXML
    public void initialize(){
        CSVReader csvReader = new CSVReader();
        csvReader.readCSV();
    }


    public void onVerArvoreClick() {
        Stage treeStage = new Stage();
        bst.populate();
        visualizer = new TreeVisualizer(bst);
        visualizer.start(treeStage);
    }
}