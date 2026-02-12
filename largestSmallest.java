package Arrays;

import java.util.Scanner;

public class largestSmallest {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = sc.nextInt();
        int[] values = new int[n];
        System.out.println("Enter the array values : ");
        for (int i = 0; i < n; i++) {
            values[i] = sc.nextInt();
        }
        int smallest = values[0];
        int largest = values[0];
        for (int num : values){
            if (num > largest){
                largest = num;
            }if (num < smallest){
                smallest = num;
            }
        }
        System.out.println("The smallest are : " + smallest);
        System.out.println("The largest are : " + largest);
    }
}
