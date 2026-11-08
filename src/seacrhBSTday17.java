import org.w3c.dom.Node;

public class seacrhBSTday17 {
    public static NodeTree insert(NodeTree root,int value){
        if(root==null){
            return new NodeTree(value);
        }
        if(value<root.data){
            root.left=insert(root.left,value);
        }
        if(value>root.data){
            root.right=insert(root.right,value);
        }
        return root;
    }
    public static void inorder(NodeTree root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);

        inorder(root);
    }

    public static boolean search(NodeTree root, int key) {
        if (root == null) {
            return false;
        }
        if (root.data == key) {
            return true;
        }
        if (key < root.data) {
            return search(root.left, key);
        }
        if (key > root.data) {
            return search(root.right, key);
        }
        return false;
    }
    public static void main(String[] args){
        NodeTree root=null;

        root=insert(root,50);
        root=insert(root,30);
        root=insert(root,40);
        root=insert(root,20);
        root=insert(root,70);
        root=insert(root,80);
        root=insert(root,60);
        root=insert(root,90);

        System.out.println(search(root,40));
        System.out.println(search(root,50));
        System.out.println(search(root,100));

    }

}
