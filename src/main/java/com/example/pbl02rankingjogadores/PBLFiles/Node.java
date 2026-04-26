package com.example.pbl02rankingjogadores.PBLFiles;

public class Node {
    private Player player;
    private Node left;
    private Node right;
    private Node root;

    public Node(Player player) {
        this.player = player;
        this.left = null;
        this.right = null;
        this.root = root;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Node getLeft() {
        return left;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public Node getRight() {
        return right;
    }

    public void setRight(Node right) {
        this.right = right;
    }

    public Node getRoot(){return root;}

    public void setRoot(Node root){this.root = root;}
}
