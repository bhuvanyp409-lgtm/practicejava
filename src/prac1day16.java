class NodeTree{
    int data;
    NodeTree left;
    NodeTree right;
    NodeTree(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}

public class prac1day16 {
    public static void main(String[] args){
        NodeTree root=new NodeTree(10);
        root.left=new NodeTree(20);
        root.right=new NodeTree(30);
        root.left.left=new NodeTree(40);
        root.left.right=new NodeTree(50);

        System.out.println(root.data);
    }
}
