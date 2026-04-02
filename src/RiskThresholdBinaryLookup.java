public class RiskThresholdBinaryLookup {

    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                System.out.println("Linear: threshold=" + target + " -> found at index " + i + " (" + comparisons + " comps)");
                return;
            }
        }

        System.out.println("Linear: threshold=" + target + " -> not found (" + comparisons + " comps)");
    }

    public static int floorValue(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int floor = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return floor;
    }

    public static int ceilingValue(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ceil = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                ceil = arr[mid];
                high = mid - 1;
            }
        }

        return ceil;
    }

    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};

        System.out.println("Sorted risks: [10, 25, 50, 100]");

        linearSearch(risks, 30);

        int floor = floorValue(risks, 30);
        int ceiling = ceilingValue(risks, 30);

        System.out.println("Binary floor(30): " + floor + ", ceiling: " + ceiling);
    }
}