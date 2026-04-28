import java.util.Arrays;
public class Experiment {
    private final Sort sort = new Sort();
    private final Searcher searcher = new Searcher();
    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        long start = System.nanoTime();
        if (type.equalsIgnoreCase("basic")) {
            sort.basicSort(copy);
        } else {
            sort.advancedSort(copy);
        }
        return System.nanoTime() - start;
    }
    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();
        searcher.search(arr, target);
        return System.nanoTime() - start;
    }
    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};
        for (int size : sizes) {
            System.out.println("\nSize: " + size);
            int[] randomArr = sort.generateRandomArray(size);
            int target = randomArr[size / 2];
            long bubble = measureSortTime(randomArr, "basic");
            long merge = measureSortTime(randomArr, "advanced");
            long search = measureSearchTime(randomArr, target);
            System.out.println("Random array:");
            System.out.println("Bubble: " + bubble + " ns");
            System.out.println("Merge: " + merge + " ns");
            System.out.println("Search: " + search + " ns (index " + searcher.search(randomArr, target) + ")");
            int[] sortedArr = Arrays.copyOf(randomArr, size);
            Arrays.sort(sortedArr);
            target = sortedArr[size / 2];
            bubble = measureSortTime(sortedArr, "basic");
            merge = measureSortTime(sortedArr, "advanced");
            search = measureSearchTime(sortedArr, target);
            System.out.println("Sorted array:");
            System.out.println("Bubble: " + bubble + " ns");
            System.out.println("Merge: " + merge + " ns");
            System.out.println("Search: " + search + " ns (index " + searcher.search(sortedArr, target) + ")");
        }
    }
}

