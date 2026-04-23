
public class BinarySearchTree {

    private Node root;

    public BinarySearchTree() {
        this.root = null;
    }

    public void insert(Player p) {
        root = insert(root, p);
        //root sempre vai receber root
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

    private void delete(Node current){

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
