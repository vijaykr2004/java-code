public class BST {
    class Node{
        int data;
        Node left, right;
        Node(int data){
            this.data = data;
            left = right = null;
        }
    }
    Node root;
    Node  insert(Node root,int data){
        if(root == null){
            root = new Node(data);
            return root;
        }
        if(data < root.data)
        root.left = insert(root.left,data);
        else
        root.right = insert(root.right,data);
        return root;
        
    }
    void display(){
        System.out.println("Inorder Traversal of BST:");
        inorder(root);
        System.out.println();
        System.out.println("Preorder Traversal of BST:");
        preorder(root);
        System.out.println();
        System.out.println("Postorder Traversal of BST:");
        postorder(root);
        System.out.println();

    }
    void inorder(Node root){
        if(root != null){
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }
    void preorder(Node root){
        if(root != null){
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }
    void postorder(Node root){
        if(root != null){
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }  
    public static void main(String[] args) {
        BST tree = new BST();
        tree.root = tree.insert(tree.root,50);
        tree.insert(tree.root,30);
        tree.insert(tree.root,20);
        tree.insert(tree.root,40);
        tree.insert(tree.root,70);
        tree.insert(tree.root,60);
        tree.insert(tree.root,80);
        tree.display();

    }
}
