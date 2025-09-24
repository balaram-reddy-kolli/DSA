import java.util.*;
public class Tree1 {
    public static void main(String[] args) {
        /*Scanner s=new Scanner(System.in);
        BinaryTree tree = new BinaryTree();
        tree.populate(s);
        tree.prettyDisplay();*/

        BST t= new BST();
        int[] nums={1,4,4,5,5};
        t.populateSorted(nums);
        t.display();


    }

}
