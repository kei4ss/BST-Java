import tree.AVL;
import tree.BST;

static Random random = new Random();

void main() {
    double base = 10;

    List<Integer> fase1 = randomListNumbers(Math.round(Math.pow(base, 2)));
    List<Integer> fase2 = randomListNumbers(Math.round(Math.pow(base, 3)));
    List<Integer> fase3 = randomListNumbers(Math.round(Math.pow(base, 4)));
    List<Integer> fase4 = randomListNumbers(Math.round(Math.pow(base, 5)));

    Map<StatisResponse, Long> dataFase1 = getStatsFromBstAndAvl(fase1);
    Map<StatisResponse, Long> dataFase2 = getStatsFromBstAndAvl(fase2);
    Map<StatisResponse, Long> dataFase3 = getStatsFromBstAndAvl(fase3);
    Map<StatisResponse, Long> dataFase4 = getStatsFromBstAndAvl(fase4);

    List<Map<StatisResponse, Long>> allFasesData = new ArrayList<>(List.of(dataFase1, dataFase2, dataFase3, dataFase4));

    long bst_insert_average = getAverage(StatisResponse.BST_INSERT, allFasesData);
    long bst_random_average = getAverage(StatisResponse.BST_RANDOM, allFasesData);
    long bst_no_inserted_average = getAverage(StatisResponse.BST_NON_EXISTENT, allFasesData);
    long avl_insert_average = getAverage(StatisResponse.AVL_INSERT, allFasesData);
    long avl_random_average = getAverage(StatisResponse.AVL_RANDOM, allFasesData);
    long avl_no_inserted_average = getAverage(StatisResponse.AVL_NON_EXISTENT, allFasesData);

    System.out.println();
    System.out.println("=".repeat(40));
    System.out.println("== SUMMARY ==");
    System.out.println("  BST DATA");
    System.out.printf ("    insert time average: %d ms\n", bst_insert_average / 1_000_000);
    System.out.printf ("    Search random elements time average: %d ms\n", bst_random_average / 1_000_000);
    System.out.printf ("    Search no inserted element time average: %d ns\n", bst_no_inserted_average);
    System.out.println("  AVL DATA");
    System.out.printf ("    insert average: %d ms\n", avl_insert_average / 1_000_000);
    System.out.printf ("    Search random elements time average: %d ms\n", avl_random_average / 1_000_000);
    System.out.printf ("    Search no inserted element time average: %d ns\n", avl_no_inserted_average);
    System.out.println("=".repeat(40));

}

enum StatisResponse {
    BST_INSERT,
    BST_RANDOM,
    BST_NON_EXISTENT,
    AVL_INSERT,
    AVL_RANDOM,
    AVL_NON_EXISTENT

}

Long getAverage(StatisResponse field, List<Map<StatisResponse, Long>> data){
    Long average = 0l;
    for(Map<StatisResponse, Long> m : data) {
        average += m.get(field);
    }
    return average / data.size();
}

Map<StatisResponse, Long> getStatsFromBstAndAvl(List<Integer> elements){
    BST bst = new BST();
    AVL avl = new AVL();

    System.out.println();
    System.out.println("=".repeat(40));

    long bstInsertTime = getExecutionTime(()-> bst.insert(elements));
    long avlInsertTime = getExecutionTime(()-> avl.insert(elements));

    int elementsSize = elements.size();

    // Getting 50% random of list value
    List<Integer> halfRandom = getRandomHalf(elements);
    long searchRandomBST = getExecutionTime(()-> {for(Integer i : halfRandom) bst.find(i);});
    long searchRandomAVL = getExecutionTime(()-> {for(Integer i : halfRandom) avl.getNodeByValue(i);});

    // 50% no-inserted values
    int no_inserted_element = elementsSize + 10; //

    long searchNoInsertedValueBST = getExecutionTime(()-> bst.find(no_inserted_element));
    long searchNoInsertedValueAVL = getExecutionTime(()-> avl.getNodeByValue(no_inserted_element));

    System.out.println();
    System.out.printf("TOTAL DE ELEMENTOS INSERIDOS: %d \n", elementsSize);

    System.out.printf("\uD83D\uDC3B TEMPO DE INSERSAO BST: %d ns \n", bstInsertTime);
    System.out.printf("    Busca elementos aleatorios: %d ns \n", searchRandomBST);
    System.out.printf("    Busca elemento nao inserido: %d ns \n", searchNoInsertedValueBST);

    System.out.printf("\uD83D\uDC3C TEMPO DE INSERSAO AVL: %d ns \n", avlInsertTime);
    System.out.printf("    Busca elementos aleatorios: %d ns \n", searchRandomAVL);
    System.out.printf("    Busca elemento nao inserido: %d ns \n", searchNoInsertedValueAVL);
    System.out.println("=".repeat(40));
    System.out.println();

    Map<StatisResponse, Long> response = new HashMap<>();
    response.put(StatisResponse.BST_INSERT, bstInsertTime);
    response.put(StatisResponse.BST_RANDOM, searchRandomBST);
    response.put(StatisResponse.BST_NON_EXISTENT, searchNoInsertedValueBST);

    response.put(StatisResponse.AVL_INSERT, avlInsertTime);
    response.put(StatisResponse.AVL_RANDOM, searchRandomAVL);
    response.put(StatisResponse.AVL_NON_EXISTENT, searchNoInsertedValueAVL);


    return response;
}

long getExecutionTime(Runnable callback){
    long init = System.nanoTime();
    callback.run();
    return System.nanoTime() - init;
}

List<Integer> getRandomHalf(List<Integer> l){
    List<Integer> a = new ArrayList<>(l);
    List<Integer> r = new ArrayList<>();
    int half = a.size()/2;
    for(int i=0; i < half;i++){
        int randomIndex = random.nextInt(a.size());
        r.add(a.remove(randomIndex));
    }
    return r;
}

List<Integer> randomListNumbers(Long limit){
    List<Integer> sortNumbers = new ArrayList<>();
    for(int i=0; i < limit; i++){
        sortNumbers.add(i);
    }

    int totalSize = sortNumbers.size();
    List<Integer> randomListNumbers = new ArrayList<>();
    for(int i=0; i<totalSize;i++){
        int randomIndex = random.nextInt(sortNumbers.size());
        randomListNumbers.add(sortNumbers.remove(randomIndex));
    }

    return randomListNumbers;
}
