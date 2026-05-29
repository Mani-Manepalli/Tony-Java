public class Binary_Search {
    public static void main(String[] args) {
        int target = 4;
        int arr[] = { 1, 2, 3, 4, 5 };
        bs(target, arr);
    }

    public static void bs(int x, int arr[]) {
        int low = 0;
        int high = arr.length - 1;
        int found = 0;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (x == arr[mid]) {
                System.out.println("Element found at index " + mid + " Successfully!");

                found = 1;
                break;
            } else if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (found == 0) {
            System.out.println("Element not Found");
        }
    }
}