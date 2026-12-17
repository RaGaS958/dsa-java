import java.util.Scanner;

public class BST {

    public class Node {
        private int value;
        private int height;
        private Node left;
        private Node right;

        public Node(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }



    }
    private Node root;
     public BST()
     {
      root=null;
     }
     public BST(int val)
     {
         populate(val);
     }

    private int height(Node node) {
        if (node == null) {
            return -1;
        }
        return node.height;
    }



        public Boolean isEmpty()
        {
            return root==null;
        }

        public void display()
        {
            display(root,"root node: ");
        }
        private void display(Node node,String details)
        {
            if(node==null)
            {
                return;
            }
            System.out.println(details+node.value);
            System.out.println(details+"height ="+node.height);

            display(node.left,"Left of "+node.value+" : ");
            display(node.right,"Right of "+node.value+" : ");
        }

        public void populate(int val)
        {
            root=populate(root,val);
        }

        public Node populate(Node current,int val)
        {
            if(current==null)
            {
                Node node=new Node(val);

                return node;
            }
            else
            {
                if (val > current.value) {
                    current.right = populate(current.right,val);
                } else {
                    current.left=populate(current.left,val);
                }
            }
            current.height=1+Math.max(height(current.left),height(current.right));
            return current;
        }


        public Boolean balanced()
        {
            return balanced(root);
        }
        private boolean balanced(Node node)
        {
            if(node==null)
            {
                return true;
            }
                return Math.abs(height(node.left)-height(node.right))<=1 && balanced(node.right) && balanced(node.left);
        }

           public void populate(int []arr)
           {
               for(int i=0;i<arr.length;i++)
               {
                   this.populate(arr[i]);
               }
           }


           public void populateSorted(int [] arr,int start,int end)
           {
               if(end<start)
               {
                   return;
               }
               int mid=(start+end)/2;
               //inserting mid element
               this.populate(arr[mid]);
               //left side
               populateSorted(arr,start,mid-1);
               //right side
               populateSorted(arr,mid+1,end);
           }
            public void preorder()
            {
                preorder(root);
                System.out.println();
            }
            private void preorder(Node node)
            {
                if (node==null)
                {
                 return;
                }
                System.out.print(node.value+" ");
                preorder(node.left);
                preorder(node.right);

            }
            public void inorder()
            {
                inorder(root);
                System.out.println();
            }
            private void inorder(Node node)
            {
                if (node==null)
                {
                 return;
                }
                inorder(node.left);
                System.out.print(node.value+" ");
                inorder(node.right);

            }
            public void postorder()
            {
                postorder(root);
                System.out.println();
            }
            private void postorder(Node node)
            {
                if (node==null)
                {
                 return;
                }
                postorder(node.left);
                postorder(node.right);
                System.out.print(node.value+" ");

            }










}
