public class TernarySearch {
    int[] arr ;
    TernarySearch(int[] arr){
        this.arr = arr;
    }
    public void search(int target) {

        int left = 0;
        int right = arr.length - 1;
        int index = -1;

        while (left <= right) {
            int mid1 = left + (right - left) / 3;
            int mid2 = right - (right - left) / 3;

            if (arr[mid1] == target) {
                index = mid1;
                break;
            }

            if (arr[mid2] == target) {
                index = mid2;
                break;
            }

            if (target < arr[mid1]) {
                right = mid1 - 1;
            } else if (target > arr[mid2]) {
                left = mid2 + 1;
            } else {
                left = mid1 + 1;
                right = mid2 - 1;
            }
        }

        if (index != -1) {
            System.out.println("Element found at index " + index);
        } else {
            System.out.println("Element not found in the array");
        }
    }
}
