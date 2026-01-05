
// import java.util.Stack;
// import java.util.Queue;
// import java.util.LinkedList;

// class Graph{
// private int vertex;
// private LinkedList<Integer> []adj;
// Graph(int v){
// vertex=v;
// adj= new LinkedList[v];
// for(int i=0;i<v;i++){
// adj[i]=new LinkedList<>();

// }
// }
// void addEdge(int v,int w){
// adj[v].add(w);

// }
// void dfs(int startVertex){
//     boolean [] visited = new boolean[vertex];
//     Stack<Integer> stack = new Stack<>();   
//     stack.push(startVertex);
//     System.out.println("DFS starting from vertex " + startVertex);
//     while(!stack.isEmpty()){
//         int v = stack.pop();
//         if(!visited[v]){
//             visited[v] = true;
//             System.out.print(v + " ");
//             for(int n : adj[v]){
//                 if(!visited[n]){
//                     stack.push(n);
//                 }
//             }
//         }
//     }
// }
// void bfs(int startVertex){
//     boolean [] visited = new boolean[vertex];
//     Queue<Integer> queue = new LinkedList<>();
//     visited[startVertex] = true;
//     queue.add(startVertex);
//     System.out.println("BFS starting from vertex " + startVertex);
//     while(!queue.isEmpty()){
//         int v = queue.poll();
//         System.out.print(v + " ");
//         for(int n : adj[v]){
//             if(!visited[n]){
//                 visited[n] = true;
//                 queue.add(n);
//             }
//         }
//     }
// }
// // void DFSU(int v,boolean []visited){
// // visited[v]=true;
// // System.out.print(v+" ");
// // for(int n : adj[v]){
// // if(!visited[n]){
// // DFSU(n,visited);
// // }
// // }
// // }
// // void dfs(int startVertex){
// // boolean []visited=new boolean[vertex];

// // System.out.println("Dfs starting fron vertex"+ startVertex);
// // DFSU(startVertex,visited);


// // }
// public static void main(String []args){
// System.out.println(new Stack<>().getClass());

// Graph g=new Graph(5);
// g.addEdge(0, 1);
// g.addEdge(0, 2);
// g.addEdge(1, 3);
// g.addEdge(1, 4);
// g.addEdge(2, 4);
// g.dfs(0);
// System.out.println();
// g.bfs(0);

// }
// }
