import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TataElxsi {
    public static void main(String[] arg) {
        // 1) Reverse the string without a built-in reverse method.
        // String str = "Hello World";
        // String strUpdated = "";

        // for (int i = str.length() - 1; i >= 0; i--) {
        // strUpdated += str.charAt(i);
        // }
        // System.out.println(strUpdated);

        // 2) Find Duplicate Numbers in an Array
        // Integer[] arr = { 1, 2, 3, 4, 2, 5, 3, 6, 1 };

        // Map<Integer, Long> groupData =
        // Arrays.stream(arr).collect(Collectors.groupingBy(
        // Function.identity(),
        // LinkedHashMap::new,
        // Collectors.counting()
        // ));

        // System.out.println(groupData);

        // 3) Find the Second-Largest Number
        int[] arr = { 10, 5, 20, 8, 20, 15 };

        Integer firstLarge = null;
        Integer secondLarge = null;

        for (int num : arr) {
            if (firstLarge == null || num > firstLarge) {
                secondLarge = firstLarge;
                firstLarge = num;
            } else if (num < firstLarge && (secondLarge == null || num > secondLarge)) {
                secondLarge = num;
            }
        }

        System.out.println("firstLarge: " +firstLarge);
        System.out.println("secondLarge: " +secondLarge);
    }

}
