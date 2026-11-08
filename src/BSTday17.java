public class BSTday17 {
    public static NodeTree insert(NodeTree root,int value){
        if(root==null){
            return new NodeTree(value);
        }
        if(value< root.data){
            root.left=insert(root.left,value);
        }
        if(value>root.data) {
            root.right = insert(root.right, value);
        }
        return root;
    }
    public static void inorder(NodeTree root){
        if(root==null) return;

        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }
    public static void main(String[] args){
        NodeTree root=null;

        root=insert(root,50);
        root=insert(root,30);
        root=insert(root,70);
        root=insert(root,20);
        root=insert(root,40);

        inorder(root);
    }

}
