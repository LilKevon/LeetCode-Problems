public class BST_Linked {

    BST_Node _root;
    


    public BST_Linked(BST_Node root){
        this._root = root;

    }



    public void insert(int value){


        insert_aux(value, this._root);

    }

    public BST_Node insert_aux(int value, BST_Node node){

            if(node == null){
                node= new BST_Node(value);
                return node;

            }

            if(value > node._value){
                node._right = insert_aux(value, node._right);


            }


            else if(value < node._value){
                node._left= insert_aux(value, node._left);

            }

            return node;
    }

    public void delete(int value){
        this._root = delete_aux(value, this._root);

    } 

    public BST_Node delete_aux(int value, BST_Node root){

        if(root == null){
            return root;

        }

        if(value > root._value){
            root._right = delete_aux(value, root._right);

        }
        else if(value < root._value){
            root._left = delete_aux(value, root._left);

        }
        else{
            if(root._left == null)
            return root._right;

            else if(root._right == null)
            return root._left;

            root._value = minValue(root._right);

            root._right = delete_aux(root._value, root._right);

        
        }

        return root;

    }

    int minValue(BST_Node root){
        int minv = root._value;

        while(root._left != null){
            minv = root._left._value;
            root = root._left;

        }

        return minv;

    }

    boolean search(int value){
        return search_aux(value, this._root);

    }

    public boolean search_aux(int value, BST_Node root){

            if(root == null){
                return false;

            }
            else if(root._value == value){
                return true;

            }
            else{
                if(value > root._value){
                    return search_aux(value, root._right);

                }
                else{
                    return search_aux(value, root._left);

                }
            }


    }

    public void in_order(){

        in_order_aux(this._root);


    }

    public void in_order_aux(BST_Node root){

        if(root != null){
            in_order_aux(root._left);
            System.out.print(root._value + " ");
            in_order_aux(root._right);

        }
    }

    public void pre_order(){
        pre_order_aux(this._root);

    }

    public void pre_order_aux(BST_Node root){
        
        if(root != null){
            System.out.println(root._value + " ");
            pre_order_aux(root._left);
            pre_order_aux(root._right);

        }
    }

    public void post_order(){
        post_order_aux(this._root);

    }
    public void post_order_aux(BST_Node root){

        if(root != null){
            post_order_aux(root._left);
            post_order_aux(root._right);
            System.out.println(root._value + " ");

        }
    }

    public void level_order(){


        level_order_aux(this._root);

    }

    public int[] level_order_aux(BST_Node root){

    } 





}
