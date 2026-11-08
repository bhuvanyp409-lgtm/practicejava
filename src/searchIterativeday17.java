public class searchIterativeday17 {
    public static NodeTree insert(NodeTree root,int value){

        if(root==null){
            return new NodeTree(value);
        }
        if(value< root.data){
            root.left=insert(root.left,value);
        }
        if(value> root.data){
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

    }
    public static boolean iterative(NodeTree root,int key){
        NodeTree current=root;

        while(current!=null){
            if(current.data==key){
                return true;
            }
            else if (key<current.data){
                current=current.left;
            }
            else{
                current=current.right;
            }
        }
        return false;
    }


    public static void main(String[] args){
        NodeTree root=null;

        root=insert(root,50);
        root=insert(root,70);
        root=insert(root,20);
        root=insert(root,30);
        root=insert(root,60);
        root=insert(root,40);
        root=insert(root,80);

        System.out.println(iterative(root,20));
        System.out.println(iterative(root,25));

    }
}
