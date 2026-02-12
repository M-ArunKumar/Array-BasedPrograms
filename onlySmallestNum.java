package Arrays;

import java.util.Scanner;

public class onlySmallestNum {
    static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = sc.nextInt();
        int[] val = new int[n];
        System.out.println("Enter the array values : ");
        for (int i = 0; i < n; i++) {
            val[i] = sc.nextInt();
        }
        int smallest = val[0];
        for (int i = 1; i < n; i++) {
            if (val[i] < smallest){
                smallest = val[i];
            }
        }
        System.out.println("The smallest array number is : " + smallest);
    }
}
