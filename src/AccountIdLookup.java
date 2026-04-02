import java.util.Arrays;

public class AccountIdLookup {

    public static int linearSearchFirst(String[] arr, String target) {
        int comparisons = 0;
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                System.out.println("Linear first " + target + ": index " + i + " (" + comparisons + " comparisons)");
                return i;
            }
        }
        System.out.println("Linear first " + target + ": not found (" + comparisons + " comparisons)");
        return -1;
    }

    public static int linearSearchLast(String[] arr, String target) {
        int comparisons = 0;
        int lastIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                lastIndex = i;
            }
        }

        if (lastIndex != -1) {
            System.out.println("Linear last " + target + ": index " + lastIndex + " (" + comparisons + " comparisons)");
        } else {
            System.out.println("Linear last " + target + ": not found (" + comparisons + " comparisons)");
        }
        return lastIndex;
    }

    public static int binarySearch(String[] arr, String target) {
        int low = 0;
        int high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            comparisons++;
            int mid = (low + high) / 2;
            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) {
                int count = countOccurrences(arr, target);
                System.out.println("Binary " + target + ": index " + mid + " (" + comparisons + " comparisons), count=" + count);
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary " + target + ": not found (" + comparisons + " comparisons)");
        return -1;
    }

    public static int countOccurrences(String[] arr, String target) {
        int count = 0;
        for (String s : arr) {
            if (s.equals(target)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};

        System.out.println("Original logs: " + Arrays.toString(logs));

        linearSearchFirst(logs, "accB");
        linearSearchLast(logs, "accB");

        String[] sortedLogs = Arrays.copyOf(logs, logs.length);
        Arrays.sort(sortedLogs);
        System.out.println("Sorted logs: " + Arrays.toString(sortedLogs));

        binarySearch(sortedLogs, "accB");
        System.out.println("Time Complexity: Linear Search = O(n), Binary Search = O(log n)");
    }
}