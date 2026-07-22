package tree;

import java.util.List;

public class AVL {
    private NodeAVL root;

    public AVL(){}

    public AVL(int value){
        this.root = new NodeAVL(value);
    }

    public void insert(List<Integer> numberList){
        for(Integer i:numberList){
            this.insert(i);
        }
    }

    public void insert(int v){
        //System.out.printf("ADDING %d \n", v);
        this.root = this.insert(this.root, v);
    }

    public void showRootAndChildren(){
        System.out.printf("   %d \n", this.root.value);
        System.out.println(" /   \\");
        System.out.printf("%d    %d \n", this.root.left.value, this.root.right.value);
    }

    public NodeAVL getNodeByValue(int v){
        return this.search(this.root, v);
    }

    private NodeAVL search(NodeAVL node, int value){
        if(node == null) return null;
        else if(node.value == value) return node;
        else if(node.value < value) return this.search(node.right, value);
        else if(node.value > value) return this.search(node.left, value);
        return null;
    }

    private NodeAVL insert(NodeAVL node, int v){
        if(node == null) return new NodeAVL(v);

        if(node.value > v){
            node.left = this.insert(node.left, v);
        }
        else if (node.value < v){
            node.right = this.insert(node.right, v);
        }
        else{
            return node;
        }

        node.updateHeight();

        int FE = node.getFE();

        //        3            2
        //       2      ->   1   3
        //      1
        if(FE > 1 && v < node.left.value){
            //System.out.printf("Starting rotation right to %d \n", node.value);
            return this.rotate_right(node);
        }
        //    3           4
        //     4   ->    3 5
        //      5
        if(FE < -1 && v > node.right.value){
            //System.out.printf("Starting rotation left to %d \n", node.value);
            return this.rotate_left(node);
        }

        //     3          3       2
        //    1   ->     2  ->   1 3
        //     2        1
        if(FE > 1 && v > node.left.value){
            //IO.println("Starting double rotation: LEFT-RIGHT");
            node.left = this.rotate_left(node.left);
            return this.rotate_right(node);
        }

        //   3          3              4
        //      5   ->    4    ->     3  5
        //    4             5
        if(FE < -1 && v < node.right.value){
            //IO.println("Starting double rotation: RIGHT-LEFT");
            node.right = this.rotate_right(node.right);
            return this.rotate_left(node);
        }

        return node;
    }

    private NodeAVL rotate_right(NodeAVL node){
        NodeAVL x = node.left;
        NodeAVL subTree = x.right;

        x.right = node;
        node.left = subTree;

        node.updateHeight();
        x.updateHeight();

        return x;
    }

    private NodeAVL rotate_left(NodeAVL node){
        NodeAVL x = node.right;
        NodeAVL subTree = x.left;

        x.left = node;
        node.right = subTree;

        node.updateHeight();
        x.updateHeight();

        return x;
    }
}
