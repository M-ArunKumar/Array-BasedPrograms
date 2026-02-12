package Arrays;

import java.util.HashSet;
import java.util.Scanner;

public class removeDuplicates {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = sc.nextInt();
        int[] value = new int[n];
        System.out.println("Enter the values of the array : ");
        for (int i = 0; i < n; i++) {
            value[i] = sc.nextInt();
        }
        System.out.println("Array after removing the duplicates : ");
        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < i; j++) {
                if (value[i] == value[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate){
                System.out.print(value[i] + " ");
            }
        }
    }
}
