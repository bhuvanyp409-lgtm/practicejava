public class treehieghtday16 {
    public int height(NodeTree tree) {
        if (tree == null) {
            return -1;
        }
        int leftheight = height(tree.left);
        int rightheight = height(tree.right);

        return 1+Math.max(leftheight,rightheight);

    }
    public static void main(String[] args){
        NodeTree root=new NodeTree(10);
        root.left=new NodeTree(20);
        root.right=new NodeTree(30);
        root.left.left=new NodeTree(40);
        root.left.right=new NodeTree(50);

        treehieghtday16 obj=new treehieghtday16();
        System.out.println(obj.height(root));
    }
}
