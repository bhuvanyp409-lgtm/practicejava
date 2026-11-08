public class inorderday16 {
    public void inorder(NodeTree tree){
        if(tree==null){
            return;
        }
        inorder(tree.left);
        System.out.println(tree.data);
        inorder(tree.right);
    }
    public static void main(String[] args){
        NodeTree root=new NodeTree(10);
        root.left=new NodeTree(20);
        root.right=new NodeTree(30);
        root.left.left=new NodeTree(40);
        root.left.right=new NodeTree(50);

        inorderday16 obj=new inorderday16();
        obj.inorder(root);
    }
}
