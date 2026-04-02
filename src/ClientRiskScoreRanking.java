import java.util.Arrays;

public class ClientRiskScoreRanking {

    static class Client {
        String name;
        int riskScore;
        double accountBalance;

        Client(String name, int riskScore, double accountBalance) {
            this.name = name;
            this.riskScore = riskScore;
            this.accountBalance = accountBalance;
        }
    }

    public static Client[] bubbleSortAscending(Client[] clients) {
        Client[] arr = Arrays.copyOf(clients, clients.length);
        int swaps = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }

        System.out.println("Bubble (asc): " + format(arr) + " // Swaps: " + swaps);
        return arr;
    }

    public static Client[] insertionSortDescending(Client[] clients) {
        Client[] arr = Arrays.copyOf(clients, clients.length);

        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 &&
                    (arr[j].riskScore < key.riskScore ||
                            (arr[j].riskScore == key.riskScore &&
                                    arr[j].accountBalance > key.accountBalance))) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        System.out.println("Insertion (desc): " + format(arr));
        return arr;
    }

    public static void printTopRisks(Client[] clients, int top) {
        int count = Math.min(top, clients.length);
        System.out.print("Top " + count + " risks: ");
        for (int i = 0; i < count; i++) {
            System.out.print(clients[i].name + "(" + clients[i].riskScore + ")");
            if (i < count - 1) System.out.print(", ");
        }
        System.out.println();
    }

    public static String format(Client[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i].name).append(":").append(arr[i].riskScore);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 7000),
                new Client("clientB", 50, 6000)
        };

        System.out.println("Input: [clientC:80, clientA:20, clientB:50]");
        bubbleSortAscending(clients);
        Client[] desc = insertionSortDescending(clients);
        printTopRisks(desc, 3);
    }
}