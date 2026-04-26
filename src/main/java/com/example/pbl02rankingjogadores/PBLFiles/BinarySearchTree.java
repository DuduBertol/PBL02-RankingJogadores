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
        //root sempre vai receber root
        //(a ref começa sempre na root, e vai descendo)
        //a partir disso (nos nodes abaixo na árvore) quem faz o trabalho é a recursão
    }

    private Node insert(Node current, Player p) {
        if (current == null){
            current = new Node(p); //AQUI ACONTECE A REAL INSERCAO
        } else {

            //valor > atual = DIREITA
            if (p.getRanking() > current.getPlayer().getRanking()) {
                current.setRight(insert(current.getRight(), p));
            }
            //valor <= atual = ESQUERDA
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

        if (ranking > currentRanking) { //valor > atual = DIREITA
            return search(current.getRight(), ranking);
        } else if (ranking < currentRanking) { //valor <= atual = ESQUERDA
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

        if (ranking > currentRanking) { //valor > atual = DIREITA
            current.setRight(remove(current.getRight(), ranking, name));
        } else if (ranking < currentRanking) { //valor < atual = ESQUERDA
            current.setLeft(remove(current.getLeft(), ranking, name));
        } else {
            if (current.getPlayer().getNickname().equals(name)) {
                if (current.getLeft() == null) { //nao achei esquerda, só tem direita
                    return current.getRight();
                } else if (current.getRight() == null) { //nao achei direita, só tem esquerda
                    return current.getLeft();
                }


                Node successor = getMin(current.getRight());
                current.setPlayer(successor.getPlayer());

                // Remove o nó sucessor original da subárvore direita
                current.setRight(remove(current.getRight(), successor.getPlayer().getRanking(), successor.getPlayer().getNickname()));
                //é o menor entre os maiores que o Root, sendo assim não precisamos checar o left (vai ser sempre nulo)
            } else {
                current.setLeft(remove(current.getLeft(), ranking, name));
            }
        }
//        } else { //achei o nó
//            // Caso 1 e Caso 2: Nó com apenas um filho ou nenhum
//            if (current.getLeft() == null) { //nao achei esquerda, só tem direita
//                return current.getRight();
//            } else if (current.getRight() == null) { //nao achei direita, só tem esquerda
//                return current.getLeft();
//            }
//
//            // Caso 3: Nó com dois filhos
//            // Busca o menor nó da subárvore à direita (o sucessor)
//            //successor = o menor numero entre os maiores que o removido
//            Node successor = getMin(current.getRight());
//            current.setPlayer(successor.getPlayer());
//
//            // Remove o nó sucessor original da subárvore direita
//            current.setRight(remove(current.getRight(), successor.getPlayer().getRanking()));
//            //é o menor entre os maiores que o Root, sendo assim não precisamos checar o left (vai ser sempre nulo)
//        }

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

    // Metodo auxiliar para o Caso 3: Encontra o menor nó de uma subárvore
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

    /*
    [ X ] public void insert(Jogador j)
    [   ] public bool search(String name)
    [   ] public Player remove(String name)
    [ X ] private Node insert(Node current, Jogador j)
    [   ] private Node search(Node current, String name)
    [   ] private Node remove(Node current, String name)
    [ X  ] public void inOrder() -> Opcional
     */
}
