import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

public class WordFrequency {

    public static void main(String[] args)
            throws FileNotFoundException {

        List<String> words = new ArrayList<>();

        Scanner input = new Scanner(new File("sample.txt"), "UTF-8");

        // Read and clean the words
        while (input.hasNext()) {
            String word = input.next().toLowerCase(Locale.ROOT);
            word = word.replaceAll("[,.?!]", "");

            if (!word.isEmpty()) {
                words.add(word);
            }
        }

        input.close();

        // TreeMap implementation
        System.out.println("TreeMap Results:");

        long treeStart = System.nanoTime();

        Map<String, Integer> treeMap = new TreeMap<>();

        for (String word : words) {
            if (treeMap.containsKey(word)) {
                treeMap.put(word, treeMap.get(word) + 1);
            } else {
                treeMap.put(word, 1);
            }
        }

        printTopFive(treeMap);

        long treeEnd = System.nanoTime();

        System.out.println("Execution time: "
                + (treeEnd - treeStart) / 1000000.0 + " ms");

        // HashMap implementation
        System.out.println("\nHashMap Results:");

        long hashStart = System.nanoTime();

        Map<String, Integer> hashMap = new HashMap<>();

        for (String word : words) {
            if (hashMap.containsKey(word)) {
                hashMap.put(word, hashMap.get(word) + 1);
            } else {
                hashMap.put(word, 1);
            }
        }

        printTopFive(hashMap);

        long hashEnd = System.nanoTime();

        System.out.println("Execution time: "
                + (hashEnd - hashStart) / 1000000.0 + " ms");
    }

    // Find the five most frequent words without sorting
    public static void printTopFive(Map<String, Integer> map) {

        List<String> selectedWords = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            String topWord = null;
            int maxCount = 0;

            for (Map.Entry<String, Integer> entry : map.entrySet()) {

                String word = entry.getKey();
                int count = entry.getValue();

                if (word.length() > 6 && !selectedWords.contains(word)) {

                    if (count > maxCount ||
                        (count == maxCount && topWord != null
                        && word.compareTo(topWord) < 0)) {

                        maxCount = count;
                        topWord = word;
                    }
                }
            }

            if (topWord == null) {
                break;
            }

            System.out.println(topWord + ": " + maxCount);
            selectedWords.add(topWord);
        }
    }
}