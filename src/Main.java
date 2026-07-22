import tree.AVL;
import tree.BST;

static Random random = new Random();

void main() {
    double base = 10;

    List<Integer> fase1 = randomListNumbers(Math.round(Math.pow(base, 3)));
    List<Integer> fase2 = randomListNumbers(Math.round(Math.pow(base, 4)));
    List<Integer> fase3 = randomListNumbers(Math.round(Math.pow(base, 5)));
    List<Integer> fase4 = randomListNumbers(Math.round(Math.pow(base, 6)));

    Map<StatisResponse, Long> dataFase1 = getStatsFromBstAndAvl(fase1);
    Map<StatisResponse, Long> dataFase2 = getStatsFromBstAndAvl(fase2);
    Map<StatisResponse, Long> dataFase3 = getStatsFromBstAndAvl(fase3);
    Map<StatisResponse, Long> dataFase4 = getStatsFromBstAndAvl(fase4);

    List<Map<StatisResponse, Long>> allFasesData = new ArrayList<>(List.of(dataFase1, dataFase2, dataFase3, dataFase4));

    long bst_insert_average = getAverage(StatisResponse.BST_INSERT, allFasesData);
    long avl_insert_average = getAverage(StatisResponse.AVL_INSERT, allFasesData);

    System.out.println();
    System.out.println("=".repeat(40));
    System.out.println("== SUMMARY ==");
    System.out.println("  BST DATA");
    System.out.printf ("    insert average: %d ms\n", bst_insert_average / 1_000_000);
    System.out.println("  AVL DATA");
    System.out.printf ("    insert average: %d ms\n", avl_insert_average / 1_000_000);
    System.out.println("=".repeat(40));
}

enum StatisResponse {
    BST_INSERT,
    AVL_INSERT,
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
    int lastElementIndex = elementsSize - 1;

    long searchLastBST = getExecutionTime(()-> bst.find(elements.get(lastElementIndex)));
    long searchLastAVL = getExecutionTime(()-> avl.getNodeByValue(elements.get(lastElementIndex)));

    long searchRandomBST = getExecutionTime(()-> bst.find(elements.get(random.nextInt(elementsSize))));
    long searchRandomAVL = getExecutionTime(()-> avl.getNodeByValue(elements.get(random.nextInt(elementsSize))));

    System.out.println();
    System.out.printf("TOTAL DE ELEMENTOS INSERIDOS: %d \n", elementsSize);
    System.out.printf("\uD83D\uDC3B TEMPO DE INSERSAO BST: %d ns \n", bstInsertTime);
    System.out.printf("    Busca do ultimo elemento: %d ns \n", searchLastBST);
    System.out.printf("    Busca elemento aleatorio: %d ns \n", searchRandomBST);
    System.out.printf("\uD83D\uDC3C TEMPO DE INSERSAO AVL: %d ns \n", avlInsertTime);
    System.out.printf("    Busca do ultimo elemento: %d ns \n", searchLastAVL);
    System.out.printf("    Busca elemento aleatorio: %d ns \n", searchRandomAVL);
    System.out.println("=".repeat(40));
    System.out.println();

    Map<StatisResponse, Long> response = new HashMap<>();
    response.put(StatisResponse.BST_INSERT, bstInsertTime);
    response.put(StatisResponse.AVL_INSERT, avlInsertTime);

    return response;
}

long getExecutionTime(Runnable callback){
    long init = System.nanoTime();
    callback.run();
    return System.nanoTime() - init;
}

List<Integer> randomListNumbers(Long limit){
    List<Integer> sortNumbers = new ArrayList<>();
    for(int i=0; i <= limit; i++){
        sortNumbers.add(i);
    }

    List<Integer> randomListNumbers = new ArrayList<>();
    for(int i=0; i<sortNumbers.size();i++){
        int randomIndex = random.nextInt(sortNumbers.size());
        randomListNumbers.add(sortNumbers.remove(randomIndex));
    }

    return randomListNumbers;
}
