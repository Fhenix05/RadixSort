import java.io.*;
import java.util.*;


public class RadixSort {


    public static List<Integer> readNumbers(String inputPath) throws IOException {
        List<Integer> numbers = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(inputPath));
        String line;
        while ((line = br.readLine()) != null) {
            try {
                numbers.add(Integer.parseInt(line.trim()));
            } catch (NumberFormatException e) {
            }
        }
        br.close();
        return numbers;
    }
}