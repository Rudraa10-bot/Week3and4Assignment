import java.util.ArrayList;
import java.util.List;

public class TransactionFeeSorting {

    static class Transaction {
        String id;
        double fee;
        String timestamp;

        Transaction(String id, double fee, String timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return id + ":" + fee;
        }

        public String toFeeTimestampString() {
            return id + ":" + fee + "@" + timestamp;
        }
    }

    public static List<Transaction> bubbleSortByFee(List<Transaction> transactions) {
        List<Transaction> list = new ArrayList<>(transactions);
        int n = list.size();
        int swaps = 0;
        int passes = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }

        System.out.println("BubbleSort (fees): " + formatFeeList(list) + " // " + passes + " passes, " + swaps + " swaps");
        return list;
    }

    public static List<Transaction> insertionSortByFeeAndTimestamp(List<Transaction> transactions) {
        List<Transaction> list = new ArrayList<>(transactions);

        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    (list.get(j).fee > key.fee ||
                            (list.get(j).fee == key.fee &&
                                    list.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }

        System.out.println("InsertionSort (fee+ts): " + formatFeeTimestampList(list));
        return list;
    }

    public static void highFeeOutliers(List<Transaction> transactions) {
        List<String> outliers = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.fee > 50) {
                outliers.add(t.id + ":" + t.fee);
            }
        }

        if (outliers.isEmpty()) {
            System.out.println("High-fee outliers: none");
        } else {
            System.out.println("High-fee outliers: " + outliers);
        }
    }

    public static String formatFeeList(List<Transaction> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).toString());
            if (i < list.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static String formatFeeTimestampList(List<Transaction> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).toFeeTimestampString());
            if (i < list.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        System.out.println("Input transactions:");
        for (Transaction t : transactions) {
            System.out.println(t.id + ", fee=" + t.fee + ", ts=" + t.timestamp);
        }

        bubbleSortByFee(transactions);
        insertionSortByFeeAndTimestamp(transactions);
        highFeeOutliers(transactions);
    }
}