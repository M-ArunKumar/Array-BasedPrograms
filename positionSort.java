package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class positionSort {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = sc.nextInt();
        int[] value = new int[n];
        System.out.println("Enter the array value : ");
        for (int i = 0; i < n; i++) {
            value[i] = sc.nextInt();
        }
        List<Integer> oddPos = new ArrayList<>();
        List<Integer> evenPos = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0){
                oddPos.add(value[i]);
            }else evenPos.add(value[i]);
        }
        Collections.sort(oddPos, Collections.reverseOrder());
        Collections.sort(evenPos);
        List<Integer> merge  = new ArrayList<>();
        int oddIndex = 0, evenIndex = 0;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                merge.add(oddPos.get(oddIndex++));
            } else {
                merge.add(evenPos.get(evenIndex++));
            }
        }
        System.out.println(merge);
    }
}
