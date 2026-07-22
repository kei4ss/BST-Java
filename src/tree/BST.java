package tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Node{
    Integer value;
    Node left;
    Node right;

    public Node(Integer v){
        this.value = v;
    }

    public void addLeft(Integer value){
        if(this.left != null ) return;
        this.left = new Node(value);
    }
    public void addRight(Integer value){
        if(this.right != null ) return;
        this.right = new Node(value);
    }
}

public class BST {
    private Node root;

    public BST(){}
    public BST(Integer initialValue){
        this.root = new Node(initialValue);
    }

    // Funcoes principai

    /**
     * INSERIR
     * Insere um novo valor na arvore binaria de busca
     * @param value - Integer
     */
    public BST insert(Integer value){
        this.root = this.insert(this.root, value);
        return this;
    }
    public BST insert(List<Integer> values){
        for(Integer v : values) this.insert(v);
        return this;
    }

    /**
     * GET ALL
     * Retorna todos os elementos da arvore de busca binaria
     * da esquerda para a direita
     * @return
     */
    public List<Integer> getAll(){
        return this.seeElements(this.root);
    }


    public Node find(int value){
        return this.getNodeByValue(this.root, value);
    }

    /**
     * Verifica se a arvore esta de acordo com as regras que regem
     * a construcao de uma arvore binaria de busca
     *   - todos os valores na subárvore esquerda forem estritamente menores que o valor do nó;
     *   - todos os valores na subárvore direita forem estritamente maiores que o valor do nó;
     *   - ambas as subárvores também atenderem à mesma regra.
     * @return
     */
    public boolean isValid() {
        List<Integer> numbers = this.seeElements(this.root);
        for (Integer e : numbers){
            if(!this.nodeIsInCorrectPosition(this.root, e)) return false;
        }
        return true;
    }

    public void rightInsertForThisNode(Integer nodeValue, Integer v){
        Node n = this.getNodeByValue(this.root, nodeValue);
        if(n != null) n.addRight(v);
    }

    public void leftInsertForThisNode(Integer nodeValue, Integer v){
        Node n = this.getNodeByValue(this.root, nodeValue);
        if(n != null) n.addLeft(v);
    }

    private boolean nodeIsInCorrectPosition(Node node, Integer value){
        if(node == null){
            return false;
        }
        if(Objects.equals(node.value, value)) return true;
        
        if(value < node.value) return this.nodeIsInCorrectPosition(node.left, value);
        return this.nodeIsInCorrectPosition(node.right, value);
    }

    private List<Integer> seeElements(Node node){
        List<Integer> list = new ArrayList<Integer>();
        if(node == null) return list;
        else if(node.left == null){
            list.add(node.value);
            list.addAll(this.seeElements(node.right));
        }else{
            list.addAll(this.seeElements(node.left));
            list.add(node.value);
            list.addAll(this.seeElements(node.right));
        }
        return list;
    }

    private Node getNodeByValue(Node node, Integer value){
        if(node == null) return null;
        if (Objects.equals(node.value, value)) return node;

        Node leftSearch = this.getNodeByValue(node.left, value);
        if(leftSearch != null) return leftSearch;

        return this.getNodeByValue(node.right, value);
    }

    private Node insert(Node node, Integer value){
        if(node == null){
            return new Node(value);
        }

        if(value < node.value) node.left = this.insert(node.left, value);
        else node.right = this.insert(node.right, value);

        return node;
    }
}
