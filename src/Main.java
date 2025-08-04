public class Main {
    public static void main(String[] args) {
        //Quick Sort
//        QuickSort quickSort = new QuickSort();
//        int[] arr = {10, 7, 8, 9, 1, 5};
//
//        System.out.print("Original array: ");
//        quickSort.printArray(arr);
//
//        quickSort.quickSort(arr, 0, arr.length - 1);
//
//        System.out.print("Sorted array:   ");
//        quickSort.printArray(arr);

//        //BinarySearch
//        int[] binaryArr = {1, 3, 5, 7, 9, 10, 11, 12, 13, 15, 17, 19};
//        int target = 5;
//        BinarySearch binarySearch = new BinarySearch(binaryArr);
//        binarySearch.search(target);

        //BinarySearch
//        int[] arr = {1, 3, 5, 7, 9, 10, 11, 12, 13, 15, 17, 19};
//        int target = 11;
//        TernarySearch binarySearch = new TernarySearch(arr);
//        binarySearch.search(target);
//greedyKnapsack
        GreedyKnapsack greedyKnapsack = new GreedyKnapsack();
        int[] values = {60, 100, 120};
        int[] weights = {10, 20, 30};
        int capacity = 50;

        float maxValue = greedyKnapsack.greedyKnapsack(values, weights, capacity);
        System.out.printf("Maximum value in knapsack = %.2f\n", maxValue);
    }
}