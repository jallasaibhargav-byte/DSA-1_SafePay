import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("SafePay test build OK");
        System.out.print("Enter sample batch size (or press Enter for 1000): ");
        String line = scanner.nextLine().trim();

        int batchSize = 1000;
        if (!line.isEmpty()) {
            batchSize = Integer.parseInt(line);
        }

        System.out.println("Loaded batch size: " + batchSize + " transactions");
        System.out.println("Pending modules: Replay, Structuring, PrefixSum, Burst, BinarySearch, MonotonicDeque");

        scanner.close();
    }
}