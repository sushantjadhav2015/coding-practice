import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;

// public class JavaProgram {
//     public static void main(String args[]) {
//         List<String> users = Arrays.asList("sushant", "shital", "shrisha");
//         // Import necessary classes

//         List<String> sortedList = users.stream()
//                 .sorted()
//                 .collect(Collectors.toList());

//         System.out.println(sortedList);
//     }
// }

// 2) find the prefix in the given list
// public class JavaProgram {
//     public String getPrefix(String[] strs) {
//         if (strs == null || strs.length == 0)
//             return "";
//         String prefix = strs[0];

//         for (int i = 1; i < strs.length; i++) {
//             while (!strs[i].startsWith(prefix)) {
//                 prefix = prefix.substring(0, prefix.length() - 1);
//                 if (prefix.isEmpty())
//                     return "";
//             }
//         }
//         return prefix;
//     }

//     public static void main(String[] args) {
//         String[] strs = { "suahnt", "shital", "shrisha" };
//         System.out.println("Prefix: " + new JavaProgram().getPrefix(strs));
//     }
// }

// 3) find even numbers in the given list
// public class JavaProgram {
//     public static void main(String[] args) {
//         Integer[] numbers = { 1, 2, 3, 4, 5, 6 };
//         List<Integer> nums = new ArrayList<>(Arrays.asList(numbers));

//         List<Integer> evenNumbers = nums.stream()
//                 .filter(num -> num % 2 == 0)
//                 .collect(Collectors.toList());
//         System.out.println(evenNumbers);
//     }
// }

// 4) Group anagrams
// public class JavaProgram {
//     public static void main(String[] args) {
//         String[] str = { "eat", "tea", "tan", "ate", "nat", "bat" };
//         List<String> data = new ArrayList<>(Arrays.asList(str));

//         // Group anagrams using a HashMap
//         HashMap<String, List<String>> groupOfAnagrams = new HashMap<>();

//         for (String s : data) {
//             char[] chars = s.toCharArray();
//             Arrays.sort(chars);
//             String key = new String(chars);

//             if (!groupOfAnagrams.containsKey(key)) {
//                 groupOfAnagrams.put(key, new ArrayList<>());
//             }

//             groupOfAnagrams.get(key).add(s);
//         }

//         // This is with the stream API and Collectors.groupingBy method
//         Map<String, List<String>> groups = data.stream()
//                 .collect(Collectors.groupingBy(s -> {
//                     char[] chars = s.toCharArray();
//                     Arrays.sort(chars);
//                     return new String(chars);
//                 }));

//         for (List<String> group : groups.values()) {
//             System.out.println(group + " " + group.size());
//         }
//     }
// }

// 5) Find first non-repeating character in a string
// public class JavaProgram {
//     public static void main(String[] args) {
//         String str = "sushant";

//         char[] chars = str.toCharArray();

//         boolean isDuplicate;
//         for (int i = 0; i < chars.length; i++) {
//             isDuplicate = false;
//             for (int j = 0; j < chars.length; j++) {
//                 if (i != j && chars[i] == chars[j]) {
//                     isDuplicate = true;
//                 }
//             }
//             if (!isDuplicate) {
//                 System.out.println("Unique character: " + chars[i]);
//                 break;
//             }
//         }
//     }
// }

// 6) Find the second largest numebr
// public class JavaProgram{
//     public static void main(String[] args) {
//         Integer[] num = {11,0,8,15,2,9,13};

//         for (int i = 0; i < num.length; i++) {
//             for(int j= i+1; j < num.length; j++) {
//                 if (num[i] < num[j]) {
//                     int temp = num[i];
//                     num[i] = num[j];
//                     num[j] = temp;
//                 }
//             }
//         }
//         System.out.println("Second largest number: " + num[1]);
//     }
// }

// Arrage the list in ascending order
// public class JavaProgram {
//     public static void main(String[] args) {
//         Integer[] num = { 11, 0, 8, 15, 2, 9, 13 };

//         for (int i = 0; i < num.length; i++) {
//             for (int j = i + 1; j < num.length; j++) {
//                 if (num[i] < num[j]) {
//                     int temp = num[i];
//                     num[i] = num[j];
//                     num[j] = temp;
//                 }
//             }
//         }

//         System.out.println("Ascending array :" + Arrays.asList((num)));
//     }
// }

// public class JavaProgram {

//     public static void main(String[] arg) {
//         String str = "I love my india";
//         String[] splitedStr = str.split(" ");
//         String reversedStr = "";
//         for (int i = splitedStr.length - 1; i >= 0; i--) {
//             reversedStr += splitedStr[i] + " ";
//         }

//         System.out.println(reversedStr.trim());
//     }
// }

// // Reverse the string
// public class JavaProgram {
//     public static void main(String[] arg) {
//         String str = "india";

//         char[] chars = str.toCharArray();
//         String result = "";

//         for (int i = chars.length - 1; i >= 0; i--) {
//             result += chars[i];
//         }

//         System.out.println(result);
//     }
// }