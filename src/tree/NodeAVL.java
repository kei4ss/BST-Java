package tree;

public class NodeAVL{
    public int value;
    public NodeAVL left;
    public NodeAVL right;
    public int height;

    NodeAVL(int v){
        this.value = v;
    }

    public int getHeightLeft(){
        return this.left == null ? -1 : this.left.height;
    }

    public int getHeightRight(){
        return this.right == null ? -1 : this.right.height;
    }

    public void updateHeight(){
        this.height = 1 + Math.max(
            this.getHeightLeft(),
            this.getHeightRight()
        );
    }

    public int getFE(){
        return this.getHeightLeft() - this.getHeightRight();
    }

}
