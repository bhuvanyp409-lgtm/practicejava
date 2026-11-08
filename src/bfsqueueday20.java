import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class bfsqueueday20 {
    public static void bfs(ArrayList<ArrayList<Integer>> graph,int start){
       boolean[] visited=new boolean[graph.size()];
       Queue<Integer> queue=new LinkedList<>();

       queue.offer(start);
       visited[start]=true;

       while (!queue.isEmpty()){
           int current=queue.poll();
           System.out.println(current);

           for(int neighbours:graph.get(current)){
               if(!visited[neighbours]){
                   visited[neighbours]=true;
                   queue.offer(neighbours);
               }

           }
       }

   }
   public static void main(String[] args){
       int vertex=6;
        ArrayList<ArrayList<Integer>> graph=new ArrayList<>();

        for(int i=0;i<vertex;i++){
            graph.add(new ArrayList<>());
        }
            graph.get(0).add(1);
            graph.get(0).add(2);

            graph.get(1).add(3);
            graph.get(1).add(4);

            graph.get(2).add(5);


        bfs(graph,0);
   }
}

