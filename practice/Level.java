import java.util.Queue;
import java.util.*;
class Node{
    int data;
    Node left,right;
    Node(int val){
        data=val;
        left=right=null;
    }
}
public class Level {
    public static List<List<Integer>> LevelOrder(Node root){
        
       List<List<Integer>> ans=new ArrayList<>();
       if(root==null)return ans;
       Queue <Node> q=new LinkedList<>();
       q.add(root);
       while(!q.isEmpty()){
       List<Integer> level=new ArrayList<>();
       
       int size=q.size();
       for(int i=0;i<size;i++){
        Node cur=q.poll();
        level.add(cur.data);
        if (cur.left != null) q.offer(cur.left);
        if (cur.right != null) q.offer(cur.right);
        }
        ans.add(level);
           
       }
       return ans;
    }
    public static void main(String[] args){
        // Main ob=new Main();
        Node root=new Node(0);
        root.left=new Node(1);
        root.right=new Node(2);
        root.left.left=new Node(3);
        root.left.right=new Node(4);
        root.right.left=new Node(5);
        root.right.right=new Node(6);
        root.left.left.left=new Node(7);
        // System.out.println(ob.LevelOrder(root));
        System.out.println(LevelOrder(root));
        // LevelOrder(root);
    }
}


