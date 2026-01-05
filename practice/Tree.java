public class Tree {
class Node{
    int data;
    Node left, right;
    Node(int data){
        this.data=data;
        this.left=this.right=null;
    }
}
Node root;
Tree(){
    root=null;
}
void preorder(Node node){
    if(node==null){
        return;
    }
    System.out.print(node.data + " ");
    preorder(node.left);
    preorder(node.right);
}
void inorder(Node node){
    if(node==null){
        return;
    }
    inorder(node.left);
    System.out.print(node.data + " ");
    inorder(node.right);
}
void postorder(Node node){
    if(node==null){
        return;
    }
    postorder(node.left);
    postorder(node.right);
    System.out.print(node.data + " ");
}
public static void main(String[] args) {
    Tree tree = new Tree();
    tree.root = tree.new Node(1);
    tree.root.left = tree.new Node(2);
    tree.root.right = tree.new Node(3);
    tree.root.left.left = tree.new Node(4);
    tree.root.left.right = tree.new Node(5);
    
    System.out.println("Preorder traversal of binary tree is:");
    tree.preorder(tree.root);
    System.out.println();
    System.out.println("Inorder traversal of binary tree is:");
    tree.inorder(tree.root);
    System.out.println();
    System.out.println("Postorder traversal of binary tree is:");
    tree.postorder(tree.root);
}
}





