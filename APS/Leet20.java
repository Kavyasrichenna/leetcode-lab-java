import java.util.*;

public class Leet20 {

    public static boolean validPath(int n,int[][] edges,int src,int dest){
        List<List<Integer>> graph=new ArrayList<>();
        for(int i=0;i<n;i++) graph.add(new ArrayList<>());

        for(int[] e:edges){
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }

        boolean[] vis=new boolean[n];
        return dfs(graph,src,dest,vis);
    }

    static boolean dfs(List<List<Integer>> g,int node,int dest,boolean[] vis){
        if(node==dest) return true;
        vis[node]=true;

        for(int nei:g.get(node)){
            if(!vis[nei] && dfs(g,nei,dest,vis))
                return true;
        }
        return false;
    }

    public static void main(String[] args){
        int[][] edges={{0,1},{1,2},{2,0}};
        System.out.println(validPath(3,edges,0,2));
    }
}
