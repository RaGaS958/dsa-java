import java.util.*;
public class BinaryTree {
    private  class Node{
        int value;
        Node left;
        Node right;
        public Node(int value)
        {
            this.value=value;
        }
    }

    private  Node root;

    public void populate(Scanner sc)
    {
        System.out.println("Enter the root Node:");
        int value=sc.nextInt();
        root=new Node(value);
        populates(sc,root);
    }
    private void populates(Scanner sc,Node node)
    {
        System.out.println("Want to enter in left of "+node.value+"?");
        if(sc.nextBoolean())
        {
            System.out.println("Enter the left of "+node.value);
            Node leftNode=new Node(sc.nextInt());
            node.left=leftNode;
            populates(sc,node.left);
        }
        System.out.println("Want to enter in right of "+node.value+"?");
        if(sc.nextBoolean())
        {
            System.out.println("Enter the right of "+node.value);
            Node rightNode=new Node(sc.nextInt());
            node.right=rightNode;
            populates(sc,node.right);
        }

    }

    public void display()
    {
        System.out.println("root :-"+root.value);
        displays(root);
    }
    private void displays(Node node)
    {

        if(node.left!=null)
        {
            System.out.println("Left of "+node.value+" :- "+node.left.value);
            displays(node.left);
        }
        if(node.right!=null)
        {
            System.out.println("Right of "+node.value+" :- "+node.right.value);
            displays(node.right);
        }
    }





    }

