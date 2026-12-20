import java.io.*;

public class Q2b {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("products.txt"));
             BufferedWriter bw = new BufferedWriter(new FileWriter("transformed_products.txt"))) {

            String line = br.readLine();
            if (line != null) {
                String[] words = line.split(" ");
                StringBuilder sb = new StringBuilder();
                for (String w : words) {
                    String t = w.replaceAll("[aeiouAEIOU]", "#").toUpperCase();
                    sb.append(t).append(" ");
                }
                bw.write(sb.toString().trim());
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
