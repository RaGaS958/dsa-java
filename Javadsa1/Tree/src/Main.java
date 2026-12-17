import java.util.Scanner;


public class Main {
public static void main(String[] args) {


//    BinaryTree tree=new BinaryTree();
//    Scanner sc = new Scanner(System.in);
//    tree.populate(sc);

    BST tree=new BST();
     tree.populateSorted(new  int[]{1,2,3,4,5,6,7},0,6);
     tree.preorder();
     tree.inorder();
     tree.postorder();



       }

    }
