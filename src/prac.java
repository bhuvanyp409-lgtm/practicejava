import java.util.ArrayList;

public class prac {
    public static boolean dfs(ArrayList<ArrayList<Integer>> graph,int current,int destination,boolean[] visited){
        if(current==destination) {
            return true;
        }
            visited[current]=true;

            for(int neighbours:graph.get(current)){
                if(!visited[neighbours]){
                if(dfs(graph,neighbours,destination,visited) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}
