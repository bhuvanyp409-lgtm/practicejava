public class postorderday16 {
    public void postorder(NodeTree tree){
        if(tree==null){
            return;
        }
        postorder(tree.left);
        postorder(tree.right);
        System.out.println(tree.data);

    }
    public static void main(String[] args){
        NodeTree root=new NodeTree(10);
        root.left=new NodeTree(20);
        root.right=new NodeTree(30);
        root.left.left=new NodeTree(40);
        root.left.right=new NodeTree(50);

        postorderday16 obj=new postorderday16();
        obj.postorder(root);
    }
}
