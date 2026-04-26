package com.example.pbl02rankingjogadores.PBLFiles;

import static com.example.pbl02rankingjogadores.PBLFiles.PlayersManager.players;

public class BinarySearchTree {

    private Node root;


    public BinarySearchTree() {
        this.root = null;
    }

    public Node getRoot(){return root;}

    public void populate(){
        for(int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            insert(p);
        }
    }

    public void insert(Player p) {
        root = insert(root, p);
    }

    private Node insert(Node current, Player p) {
        if (current == null){
            current = new Node(p);
        } else {

            if (p.getRanking() > current.getPlayer().getRanking()) {
                current.setRight(insert(current.getRight(), p));
            }
            else {
                current.setLeft(insert(current.getLeft(), p));
            }
        }
        return current;
    }

    public boolean search(String name) {
        int rank = PlayersManager.findPlayerRanking(name);
        Node result = search(root, rank);

        return result != null;
    }

    private Node search(Node current, int ranking) {
        if (current == null){
            return null;
        }

        int currentRanking = current.getPlayer().getRanking();

        if (ranking > currentRanking) {
            return search(current.getRight(), ranking);
        } else if (ranking < currentRanking) {
            return search(current.getLeft(), ranking);
        } else {
            return current;
        }
    }

    public Player remove(String name) {
        int rank = PlayersManager.findPlayerRanking(name);
        Node nodeToRemove = search(root, rank);

        if (nodeToRemove == null){ return null;}

        Player savedPlayer = nodeToRemove.getPlayer();
        root = remove(root, rank, name);

        for (int i = 0; i < PlayersManager.players.size(); i++) {
            Player p = PlayersManager.players.get(i);
            if (name.equals(p.getNickname())) {
                PlayersManager.players.remove(p);
            }
        }
        return savedPlayer;
    }

    private Node remove(Node current, int ranking, String name) {
        if (current == null){
            return null;
        }

        int currentRanking = current.getPlayer().getRanking();

        if (ranking > currentRanking) {
            current.setRight(remove(current.getRight(), ranking, name));
        } else if (ranking < currentRanking) {
            current.setLeft(remove(current.getLeft(), ranking, name));
        } else {
            if (current.getPlayer().getNickname().equals(name)) {
                if (current.getLeft() == null) {
                    return current.getRight();
                } else if (current.getRight() == null) {
                    return current.getLeft();
                }

                Node successor = getMin(current.getRight());
                current.setPlayer(successor.getPlayer());

                current.setRight(remove(current.getRight(), successor.getPlayer().getRanking(), successor.getPlayer().getNickname()));
            } else {
                current.setLeft(remove(current.getLeft(), ranking, name));
            }
        }

        return current;
    }

    public void inOrder() {
        inOrder(root);
    }

    private void inOrder(Node current) {
        if (current != null) {
            inOrder(current.getLeft());
            System.out.println(current.getPlayer().getNickname() + " - " + current.getPlayer().getRanking());
            inOrder(current.getRight());
        }
    }

    private Node getMin(Node current) {
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }

    private int getHeight(Node root) {
        if (root == null) {
            return 0;
        } else {
            return 1 + Math.max(getHeight(root.getLeft()), getHeight(root.getRight()));
        }
    }

    public int getHeight(){
        return getHeight(root);
    }
}
