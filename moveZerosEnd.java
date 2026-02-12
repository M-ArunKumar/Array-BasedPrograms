package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class moveZerosEnd {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array size : ");
        int n = sc.nextInt();
        int[] value = new int[n];
        System.out.println("Enter the array values : ");
        for (int i = 0; i < n; i++) {
            value[i] = sc.nextInt();
        }
        List<Integer> nonZeros = new ArrayList<>();
        List<Integer> zeros = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (value[i] != 0){
                nonZeros.add(value[i]);
            }else zeros.add(value[i]);
        }
        nonZeros.addAll(zeros);
        System.out.println("Array after moving zeros to the last" + nonZeros);
        sc.close();
    }
}
