import java.io.File;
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

        System.out.println("Total words: " + words.size());
    }
}