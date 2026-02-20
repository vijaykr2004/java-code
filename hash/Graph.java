// import java.util.*;
// class Graph{
// private int vertex;
// private LinkedList<Integer> [] adj;
// Graph(int v){
// vertex=v;
// adj=new LinkedList[v];
// for(int i=0;i<v;i++){
// adj[i]=new LinkedList<>();

// }
// }
// void addEdge(int v,int w){
// adj[v].add(w);

// }
// void DFSU(int v,boolean []visited){
// visited[v]=true;
// System.out.print(v+" ");
// for(int n : adj[v]){
// if(!visited[n]){
// DFSU(n,visited);
// }
// }
// }
// void dfs(int startVertex){
// boolean []visited=new boolean[vertex];
// System.out.println  ("Dfs starting fron vertex"+ startVertex);
// DFSU(startVertex,visited);

// 0
// public static void main(String []args){
// Graph g=new Graph(5);
// g.addEdge(0,1);
// g.addEdge(0,2);
// g.addEdge(1,3);
// g.addEdge(1,4);
// g.addEdge(2,4);
// g.dfs(0);

// }
// }
