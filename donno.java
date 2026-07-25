import java.util.*;

class donno{

    public static void printMatrix(int A[][], int rows) {
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no of nodes: ");
        int rows = sc.nextInt();

        System.out.print("Enter no of edges: ");
        int edges = sc.nextInt();

        System.out.print("Is this directed? (yes/no): ");
        String directed = sc.next();

        int A[][] = new int[rows + 1][rows + 1];

        // Initialize matrix
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows; j++) {
                A[i][j] = 0;
            }
        }

        System.out.println("\nInitial Matrix:");
        printMatrix(A, rows);

        // Read edges
        for (int i = 1; i <= edges; i++) {

            System.out.print("Enter start node, end node and weight of edge " + i + ": ");

            int snode = sc.nextInt();
            int enode = sc.nextInt();
            int weight = sc.nextInt();

            if (directed.equalsIgnoreCase("yes")) {
                A[snode][enode] = weight;
            } else {
                A[snode][enode] = weight;
                A[enode][snode] = weight;
            }
        }

        System.out.println("\nAdjacency Matrix:");
        printMatrix(A, rows);

        sc.close();
    }
}