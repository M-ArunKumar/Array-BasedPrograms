// For each number in the array:
//   - Check its current count in the map (0 if not present) using getOrDefault
//   - Add 1 to the count and update the map

package Arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class elementOccurance {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array size : ");
        int n = sc.nextInt();
        int[] value = new int[n];
        System.out.println("Enter the value of the array : ");
        for (int i = 0; i < n; i++) {
            value[i] = sc.nextInt();
        }
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : value) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Print only duplicates
        System.out.println("Duplicate elements and their counts:");
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println("Element: " + entry.getKey() + " | Count: " + entry.getValue());
            }
        }

        sc.close();
    }
}
