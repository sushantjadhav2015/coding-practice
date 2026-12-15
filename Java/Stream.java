
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream {
    public static void main(String[] args) {
        // Example usage of Java Streams
        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        // List<Integer> result = numbers.stream()
        // .skip(2)
        // .limit(2)
        // .collect(Collectors.toList());
        // System.out.println(result);

        // 2) Uppercase the words and collect them into a TreeSet
        // List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        // Set<String> upperCaseWords = words.stream().map(w -> w.toUpperCase())
        // .collect(Collectors.toCollection(TreeSet::new));
        // System.out.println(upperCaseWords);

        // 3)
        // List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        // Map<String, Integer> wordLengths = words.stream().collect(Collectors.toMap(w
        // -> w, w -> w.length()));
        // System.out.println(wordLengths);

        // 4) Partition numbers into even and odd
        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        // Map<Boolean, List<Integer>> result = numbers.stream()
        // .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        // System.out.println(result);

        // 5) Get unique numbers from the list
        // List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 4, 8, 2, 3, 8, 7, 2, 5,
        // 6);
        // List<Integer> unique =
        // numbers.stream().distinct().collect(Collectors.toList());
        // System.out.println(unique);

        // 6) Count the frequency of each character in the name
        // String name = "sushant";
        // Map<Character, Long> nameLengths = name.toLowerCase().chars().mapToObj(c ->
        // (char) c)
        // .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new,
        // Collectors.counting()));
        // System.out.println(nameLengths);

        // 7) Sort numbers in reverse order and print them
        // List<Integer> numbers = Arrays.asList(0, 1, 3, 7, 5, 2, 1, 6, 2, 4);
        // numbers.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
    }
}
