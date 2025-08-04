public class QuickSort {
    // Swap two elements
    private void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    // Partition function (uses first element as pivot)
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[low];  // First element as pivot
        int i = low + 1;
        int j = high;

        while (true) {
            // Move i forward while elements are <= pivot
            while (i <= j && arr[i] <= pivot) i++;

            // Move j backward while elements are >= pivot
            while (i <= j && arr[j] >= pivot) j--;

            if (i >= j) break;

            swap(arr, i, j);
        }

        // Place pivot in correct position
        swap(arr, low, j);

        return j; // New pivot index
    }

    // QuickSort recursive function
    public void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);   // Left part
            quickSort(arr, pivotIndex + 1, high);  // Right part
        }
    }

    // Print array
    public void printArray(int[] arr) {
        for (int num : arr)
            System.out.print(num + " ");
        System.out.println();
    }

}
