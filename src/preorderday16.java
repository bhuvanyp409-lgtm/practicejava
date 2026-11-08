public class preorderday16 {
    public void preorder(NodeTree root){
        if(root==null){
            return;
        }
        System.out.println(root.data);
        preorder(root.left);
        preorder((root.right));
    }
    public static void main(String[] args){
        NodeTree root=new NodeTree(10);
        root.left=new NodeTree(20);
        root.left.left=new NodeTree(40);
        root.left.right=new NodeTree(50);
        root.right=new NodeTree(30);

        preorderday16 obj=new preorderday16();
        obj.preorder(root);
    }
}
