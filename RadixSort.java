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
    public static void radixSort(List<Integer> arr) {
        int max = Collections.max(arr);
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    private static void countingSort(List<Integer> arr, int exp) {
        int n = arr.size();
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            int digit = (arr.get(i) / exp) % 10;
            count[digit]++;
        }


        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr.get(i) / exp) % 10;
            output[count[digit] - 1] = arr.get(i);
            count[digit]--;
        }

        for (int i = 0; i < n; i++) {
        arr.set(i, output[i]);
        }
    }
    // Commit 3: Guardar el nuevo archivo ordenado
    public static void writeNumbers(String outputPath, List<Integer> numbers) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(outputPath));
        for (int n : numbers) {
            bw.write(n + "\n");
        }
        bw.close();
    }

    public static void main(String[] args) {
        try {
            String input = "entrada.txt";
            String output = "salida_ordenada.txt";

            List<Integer> nums = readNumbers(input);
            radixSort(nums);
            writeNumbers(output, nums);

            System.out.println("Archivo ordenado generado correctamente.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }   
}