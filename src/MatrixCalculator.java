import java.util.Scanner;

public class MatrixCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean op = true;

        while (op) {
            System.out.println("\n╔═════════════════════════════════════╗");
            System.out.println("║        MATRIX CALCULATOR MENU       ║");
            System.out.println("╠═════════════════════════════════════╣");
            System.out.println("║  1. [+] Addition                    ║");
            System.out.println("║  2. [-] Subtraction                 ║");
            System.out.println("║  3. [*] Multiplication              ║");
            System.out.println("║  4. [T] Transpose                   ║");
            System.out.println("║  5. [S] Scalar Multiplication       ║");
            System.out.println("║  6. [X] Exit                        ║");
            System.out.println("╚═════════════════════════════════════╝");
            System.out.print("➤ Enter your choice (1-6): ");

            // Safe input handling to prevent crashes
            String input = scanner.next();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid input! Please type a number from 1 to 6.");
                continue;
            }

            if (choice == 6) {
                System.out.println("\nExiting... Goodbye!");
                op = false;
                continue;
            }

            if (choice < 1 || choice > 6) {
                System.out.println("\n Invalid choice. Please select a number between 1 and 6.");
                continue;
            }

            try {
                if (choice >= 1 && choice <= 3) {
                    System.out.println("\n--- Matrix A ---");
                    int[][] matrixA = createMatrix(scanner, "A");

                    System.out.println("\n--- Matrix B ---");
                    int[][] matrixB = createMatrix(scanner, "B");

                    System.out.println("\n--- Result ---");
                    if (choice == 1) {
                        display(add(matrixA, matrixB));
                    } else if (choice == 2) {
                        display(subtract(matrixA, matrixB));
                    } else {
                        display(multiply(matrixA, matrixB));
                    }
                } else if (choice == 4) {
                    System.out.println("\n--- Matrix to Transpose ---");
                    int[][] matrixA = createMatrix(scanner, "A");
                    System.out.println("\n--- Transposed Result ---");
                    display(transpose(matrixA));
                } else if (choice == 5) {
                    System.out.println("\n--- Matrix ---");
                    int[][] matrixA = createMatrix(scanner, "A");
                    System.out.print("Enter the scalar (number) to multiply by: ");
                    int scalar = scanner.nextInt();
                    System.out.println("\n--- Result ---");
                    display(scalarMultiply(matrixA, scalar));
                }
            } catch (IllegalArgumentException e) {
                System.out.println("\n ERROR: " + e.getMessage());
            }
        }
        scanner.close();
    }


    private static int[][] createMatrix(Scanner scanner, String name) {
        System.out.print("Enter number of rows for Matrix " + name + ": ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns for Matrix " + name + ": ");
        int cols = scanner.nextInt();

        int[][] matrix = new int[rows][cols];

        System.out.println("Enter the elements for Matrix " + name + " (row by row):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Element [" + (i + 1) + "][" + (j + 1) + "]: ");
                matrix[i][j] = scanner.nextInt();
            }
        }
        return matrix;
    }


    public static int[][] add(int[][] m1, int[][] m2) {
        if (m1.length != m2.length || m1[0].length != m2[0].length) {
            throw new IllegalArgumentException("Matrices must have the exact same dimensions for addition.");
        }
        int rows = m1.length;
        int cols = m1[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = m1[i][j] + m2[i][j];
            }
        }
        return result;
    }

    public static int[][] subtract(int[][] m1, int[][] m2) {
        if (m1.length != m2.length || m1[0].length != m2[0].length) {
            throw new IllegalArgumentException("Matrices must have the exact same dimensions for subtraction.");
        }
        int rows = m1.length;
        int cols = m1[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = m1[i][j] - m2[i][j];
            }
        }
        return result;
    }

    public static int[][] multiply(int[][] m1, int[][] m2) {
        if (m1[0].length != m2.length) {
            throw new IllegalArgumentException("Columns of Matrix A (" + m1[0].length + ") must match rows of Matrix B (" + m2.length + ").");
        }
        int rowsResult = m1.length;
        int colsResult = m2[0].length;
        int commonDim = m2.length;

        int[][] result = new int[rowsResult][colsResult];

        for (int i = 0; i < rowsResult; i++) {
            for (int j = 0; j < colsResult; j++) {
                for (int k = 0; k < commonDim; k++) {
                    result[i][j] += m1[i][k] * m2[k][j];
                }
            }
        }
        return result;
    }

    public static int[][] transpose(int[][] m) {
        int rows = m.length;
        int cols = m[0].length;
        int[][] result = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = m[i][j];
            }
        }
        return result;
    }

    public static int[][] scalarMultiply(int[][] m, int scalar) {
        int rows = m.length;
        int cols = m[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = m[i][j] * scalar;
            }
        }
        return result;
    }


    public static void display(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%4d ", matrix[i][j]);
            }
            System.out.println("]");
        }
    }
}