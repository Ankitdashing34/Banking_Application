import java.util.*;

// Transaction Model
class Transaction {
    String id;
    double fee;
    String timestamp; // simple string (HH:MM)

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

// Sorting Utility Class
class TransactionSorter {

    // Bubble Sort (by fee) - Stable
    public static void bubbleSort(List<Transaction> list) {
        int n = list.size();
        int passes = 0, swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;

            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {

                    // Swap
                    Collections.swap(list, j, j + 1);
                    swaps++;
                    swapped = true;
                }
            }

            // Early termination optimization
            if (!swapped) break;
        }

        System.out.println("Bubble Sort Result: " + list);
        System.out.println("Passes: " + passes + ", Swaps: " + swaps);
    }

    // Insertion Sort (by fee + timestamp) - Stable
    public static void insertionSort(List<Transaction> list) {
        int n = list.size();

        for (int i = 1; i < n; i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            // Compare fee first, then timestamp
            while (j >= 0 && compare(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j)); // shift right
                j--;
            }
            list.set(j + 1, key);
        }

        System.out.println("Insertion Sort Result: " + list);
    }

    // Comparison logic (fee + timestamp)
    private static int compare(Transaction t1, Transaction t2) {
        if (t1.fee != t2.fee) {
            return Double.compare(t1.fee, t2.fee);
        }
        return t1.timestamp.compareTo(t2.timestamp);
    }

    // Outlier detection (> $50)
    public static void detectOutliers(List<Transaction> list) {
        List<Transaction> outliers = new ArrayList<>();

        for (Transaction t : list) {
            if (t.fee > 50) {
                outliers.add(t);
            }
        }

        System.out.println("High-fee outliers (>50): " + outliers);
    }
}

// Main Class (required name)
public class Train_Management_App {

    public static void main(String[] args) {

        // Sample input
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        System.out.println("Original Transactions: " + transactions);

        int size = transactions.size();

        // Apply sorting based on batch size
        if (size <= 100) {
            TransactionSorter.bubbleSort(transactions);
        } else if (size <= 1000) {
            TransactionSorter.insertionSort(transactions);
        } else {
            System.out.println("Large dataset - use advanced sorting (not implemented)");
        }

        // Detect outliers
        TransactionSorter.detectOutliers(transactions);

        System.out.println("Processing completed.");
    }
}