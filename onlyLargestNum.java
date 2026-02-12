package Arrays;

import java.util.Scanner;

public class onlyLargestNum {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Array Size: ");
        int size = sc.nextInt();
        int[] arrayNum = new int[size];
        System.out.println("Enter the values of the array :");
        for (int i = 0; i < size; i++) {
            arrayNum[i] = sc.nextInt();
        }
        int largest = arrayNum[0];
        for (int i = 1; i < size; i++) {
            if (arrayNum[i] > largest){
                largest = arrayNum[i];
            }
        }
        System.out.println("Largest in the array is :" + largest);
    }
}
