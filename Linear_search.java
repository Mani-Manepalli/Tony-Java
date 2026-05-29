import java.util.Scanner;

public class Linear_search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i, target, found, size, arr[];
        System.out.print("Enter Size of an Array :");
        size = sc.nextInt();
        arr = new int[size];
        found = 0;
        System.out.print("Enter elements " + size + " in Array : ");
        for (i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter Target Variable to check is presented in Array : ");
        target = sc.nextInt();
        for (i = 0; i < size; i++) {
            if (target == arr[i]) {
                System.out.println("Element found at " + i);
                found = 1;
                break;
            }
        }
        if (found == 0) {
            System.out.println("Element not found in Array");
        }
        sc.close();
    }
}
