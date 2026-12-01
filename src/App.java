import common.Solution;
import common.SolutionFactory;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class App {

    private static final int year = 2026;
    private static final int day = 1;
    private static final String fileName = "input.txt";
    private static final String datasetPath = "src/datasets/%s/Day%s/%s".formatted(year, day, fileName);

    public static void main(String[] args) throws FileNotFoundException {
        List<String> dataset = getDailyDataset();
        System.out.printf("Dataset di dimensione %s caricato%n", dataset.size());

        Solution solution = SolutionFactory.getSolution(year, day);
        int result1 = (int) solution.part1(dataset);
        int result2 = (int) solution.part2(dataset);
        System.out.printf("La soluzione Part 1 Day%s è: %s\n", day, result1);
        System.out.printf("La soluzione Part 2 Day%s è: %s", day, result2);
    }

    private static List<String> getDailyDataset() throws FileNotFoundException {
        try(BufferedReader br = new BufferedReader(new FileReader(App.datasetPath))){
            List<String> list = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                list.add(line);
            }
            return list;
        } catch (IOException e) {
            return Collections.emptyList();
        }
    }
}