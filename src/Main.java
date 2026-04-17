

public class Main {
    public static void main(String[] args) {
//        Tree<Integer> tree = new Tree();
//        tree.insert(10);
//        tree.insert(7);

        BinarySearchTree tree = new BinarySearchTree();

        Player player01 = new Player("P1", 5);
        Player player02 = new Player("P2", 10);
        Player player03 = new Player("P3", 15);
        Player player04 = new Player("P4", 7);

        tree.insert(player01);
        tree.insert(player02);
        tree.insert(player03);
        tree.insert(player04);

        tree.inOrder();

    }
}