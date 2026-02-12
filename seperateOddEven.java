package Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class seperateOddEven {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array size : ");
        int n = sc.nextInt();
        int[] value = new int[n];
        System.out.println("Enter the array values : ");
        for (int i = 0; i < n; i++) {
            value[i] = sc.nextInt();
        }
        List<Integer> oddNum = new ArrayList<>();
        List<Integer> evenNum = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (value[i] % 2 == 0){
                evenNum.add(value[i]);
            } else oddNum.add(value[i]);
        }
        System.out.println("The Odd numbers are : " + oddNum);
        System.out.println("The Even numbers are : " + evenNum);
        sc.close();
    }
}
