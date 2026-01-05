//  import java.util.*;
//  import java.util.LinkedList;
//  import java.util.Queue;
//  class Node{
//         int data;
//         Node left, right;
//         Node(int data){
//             this.data = data;
//             left = right = null;
//         }
//     }
//   public class levelBinaryTree {
    
//     public  List<Integer> LevelOrder(Node root){
//     List<Integer> res = new ArrayList<>();
//     Queue<Node> q= new LinkedList<>();
//     if(root == null) return res;
//     q.add(root);
//     while(!q.isEmpty()){
//         Node curr = q.poll();
//         res.add(curr.data);
//         if(curr.left != null) 
//         q.add(curr.left);
//         if(curr.right != null) 
//         q.add(curr.right);
//     }
    
//     return res;
    
//     }
//     public static void main(String[] args) {
//         Node root = new Node(1);
//         root.left = new Node(2);
//         root.right = new Node(3);
//         root.left.left = new Node(4);   
//         root.left.right = new Node(5);
//         root.right.left = new Node(6);  
//         root.right.right = new Node(7); 
//         levelBinaryTree tree = new levelBinaryTree();
//         List<Integer> result = tree.LevelOrder(root);
//         System.out.println("Level Order Traversal: " + result);          
//     }   
// }

