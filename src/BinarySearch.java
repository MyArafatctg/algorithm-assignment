public class BinarySearch {
        int[] arr ;
        BinarySearch(int[] arr){
            this.arr = arr;
        }
        public void search(int target) {

            int left = 0;
            int right = arr.length - 1;
            int index = -1;

            while (left <= right) {
                int mid = left + (right - left) / 2;

                if (arr[mid] == target) {
                    index = mid;
                    break;
                } else if (arr[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            if (index != -1) {
                System.out.println("Element found at index " + index);
            } else {
                System.out.println("Element not found in the array");
            }
        }
}
