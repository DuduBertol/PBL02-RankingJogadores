package com.example.pbl02rankingjogadores.PBLFiles.other;

public class OldNode<T> {
    private T valor;
    private OldNode<T> left;
    private OldNode<T> right;

    public OldNode(T valor) {
        this.valor = valor;
        this.left = null;
        this.right = null;
    }

    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }

    public OldNode getLeft() {
        return left;
    }

    public void setLeft(OldNode<T> left) {
        this.left = left;
    }

    public OldNode getRight() {
        return right;
    }

    public void setRight(OldNode<T> right) {
        this.right = right;
    }
}
