import java.io.File;
import java.util.TreeMap;
import java.util.Map;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WordFrequency {

    public static void main(String[] args)
            throws FileNotFoundException {

        List<String> words = new ArrayList<>();

        Scanner input = new Scanner(new File("sample.txt"));

        while (input.hasNext()) {
            String word = input.next().toLowerCase();
            word = word.replaceAll("[,.?!]", "");

            if (!word.isEmpty()) {
                words.add(word);
            }
        }

        input.close();

        Map<String, Integer> treeMap = new TreeMap<>();

        for (String word : words) {
            if (treeMap.containsKey(word)) {
                treeMap.put(word, treeMap.get(word) + 1);
            } else {
                treeMap.put(word, 1);
            }
        }

        System.out.println(treeMap);
    }
}