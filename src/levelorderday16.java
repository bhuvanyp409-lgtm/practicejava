import java.util.LinkedList;
import java.util.Queue;

public class levelorderday16 {
    public void levelorder(NodeTree tree){
        if(tree==null){
            return;
        }
        Queue<NodeTree>queue=new LinkedList<>();
        queue.offer(tree);
        while (!queue.isEmpty()){
            NodeTree current =queue.poll();
            System.out.println(current.data);

            if(current.left!=null){
                queue.offer(current.left);

            }
            if(current!=null){
                queue.offer(current.right);
            }

        }

    }
    public static void main(String[] args){
        NodeTree root=new NodeTree(10);
        root.left=new NodeTree(20);
        root.right=new NodeTree(30);
        root.left.left=new NodeTree(40);
        root.left.right=new NodeTree(50);

        levelorderday16 obj=new levelorderday16();
        obj.levelorder(root);
    }
}
