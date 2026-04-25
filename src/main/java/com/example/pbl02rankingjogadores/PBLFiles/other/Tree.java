package com.example.pbl02rankingjogadores.PBLFiles.other;

public class Tree<T extends Comparable> {

    private OldNode<T> root;

    public Tree() {
        this.root = null;
    }

    public void insert(T valor) {
        OldNode<T> novoElemento = new OldNode<T>(valor);
        if (isEmpty()){
            this.root = novoElemento;
        } else {
            OldNode<T> atual = this.root;
            while(true){
                //verificacao se novo elemento é menor que o atual
                if (novoElemento.getValor().compareTo(atual.getValor()) < 0){
                    //se ja tem alguem na esquerda do atual eu tenho que descer mais um ate chegar no vazio
                    if (atual.getLeft() != null){
                        atual = atual.getLeft();
                    } else {
                        atual.setLeft(novoElemento);
                        break;
                    }
                    //verificacao elemento maior ou igual a atual
                    //profff: nao sei oq fazer se for igual!!!! coloco na direita ou esuqerda? aqui coloquei na direita
                } else {
                    if (atual.getRight() != null){
                        atual = atual.getRight();
                    } else {
                        atual.setRight(novoElemento);
                        break;
                    }
                }
            }
        }
    }

    //caso 1: remocao no folha (nó sem filhos)
    public void delete(T valor){
        //passo1: busca binaria
        //passo2: verificar se ele n tem nenhum filho mesmo
        //passo3: identificar no pai
        //passp4: verificar se é esquerdo ou direito
        //passp5: ponteiro(esquerdo ou direito) do pai fica null
    }

    public OldNode<T> search(T valor){
        //passo1: comeca pela root
        OldNode<T> atual = this.root;
        //passo2: comparar com a raiz
        //caso1: igual a raiz (achouuuuuuuuu)
        while (atual != null){
            if (valor.compareTo(atual.getValor()) == 0){
                return atual;
                //caso2: ainda nao achou, continua descendo => menor q a raiz
            } else if (valor.compareTo(atual.getValor()) < 0){
                atual = atual.getLeft();
                //caso3: ainda nao achou, continua descendo => maior q a raiz
            } else {
                atual = atual.getRight();
            }
        }
        return null;
    }

//
//    private Node<T> insert(Node<T> current, T valor){
//        if (current == null){
//            current = new Node<>(valor);
//        } else {
//            if (valor > current.getValor()) {
//                current.setRight(insert(current.getRight(), valor));
//            } else {
//                current.setLeft(insert(current.getLeft(), valor));
//            }
//        }
//        return null;
//    }

    public boolean isEmpty(){
        if (root == null) {
            return true;
        } else {
            return false;
        }
    }

}
