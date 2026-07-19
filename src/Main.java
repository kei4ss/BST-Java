import tree.AVL;
import tree.BST;

void main() {
    runAVLTest();
}

void runAVLTest(){
    AVL tree = new AVL();
    // This will execute a double rotation... I think
    tree.insert(1);
    tree.insert(5);
    tree.insert(3);

    // confirm
    tree.showRootAndChildren();
}

void runBSTTest(){
    /*
     * BST Valida
     * Estrutura resultante:
     *
     *           10
     *          /  \
     *         1    20
     *          \     \
     *           4     30
     *          / \
     *         3   5
     *
     */
    BST myTree = new BST();
    myTree.insert(List.of(10,1,4,3,5,20, 30));
    verifiqueBST(myTree);

    /*
     * BST que viola a propriedade na subárvore direita
     *
     * Ordem de inserção:
     * 50, 20, 70
     *
     * Estrutura resultante:
     *
     *      50
     *     /  \
     *   20    70
     *        /
     *       2
     *
     */
    BST rightInvalidTree = new BST(50);
    rightInvalidTree.insert(List.of(20, 70));
    rightInvalidTree.leftInsertForThisNode(70, 2);
    verifiqueBST(rightInvalidTree);


    /*
     * BST que viola a propriedade na subárvore esquerda
     *
     * Estrutura resultante:
     *
     *          50
     *         /  \
     *       20    70
     *      /  \
     *     4   30
     *    /
     *  10
     */
    BST leftInvalidTree = new BST(50);
    leftInvalidTree.insert(List.of(20, 70, 30, 4));
    leftInvalidTree.leftInsertForThisNode(4, 10);
    verifiqueBST(leftInvalidTree);

    /*
     * BST - caso com valores repetidos;
     *
     * Estrutura resultante:
     *
     *       5
     *      / \
     *     4   6
     *    /     \
     *   3       7
     *    \       \
     *     3       8
     *              \
     *               8
     *
     */
    BST repeatedValuesTree = new BST();
    repeatedValuesTree.insert(List.of(5,4,3,3,6,7,8,8));
    verifiqueBST(repeatedValuesTree);

    BST nullTree = new BST();
    verifiqueBST(nullTree);
}

void verifiqueBST(BST bst){
    for(Integer n : bst.getAll()){
        System.out.printf("%d ", n);
    }
    if(bst.getAll().isEmpty()) IO.print("Arvore sem elementos: ");
    IO.println(bst.isValid()?"Is valid":"Isn't valid");
}