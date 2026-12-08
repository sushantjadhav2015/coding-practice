
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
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
        // Map<String, Integer> wordLengths = words.stream().collect(Collectors.toMap(w -> w, w -> w.length()));
        // System.out.println(wordLengths);
    }
}
