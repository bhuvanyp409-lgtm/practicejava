import java.util.ArrayList;

public class dfsrecursionday20 {
    public static  void dfs(ArrayList<ArrayList<Integer>> graph,int current,boolean[] visited){
        visited[current]=true;
        System.out.println(current);

        for(int neighbours:graph.get(current)){
            if(!visited[neighbours]){
                visited[neighbours]=true;
                dfs(graph,neighbours,visited);
            }
        }

    }
    public static void main(String[] args){
        ArrayList<ArrayList<Integer>>graph=new ArrayList<>();
        int vertex=6;
        for (int i=0;i<vertex;i++){
            graph.add(new ArrayList<>());
        }
        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(0).add(2);
        graph.get(2).add(0);

        graph.get(1).add(3);
        graph.get(3).add(1);

        graph.get(1).add(4);
        graph.get(4).add(1);

        graph.get(2).add(5);
        graph.get(5).add(2);

        boolean[] visited=new boolean[graph.size()];
        dfs(graph,0,visited);
    }
}
