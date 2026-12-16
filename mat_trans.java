package Day6;
import java.util.Scanner;
public class mat_trans {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows of Matrix:");
        int r = sc.nextInt();

        System.out.println("Enter columns of Matrix:");
        int c = sc.nextInt();

        int[][] A = new int[r][c];

        System.out.println("Enter values for Matrix A:");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("The transpose of the matrix is:");
        for(int i = 0; i < c; i++) {
            for(int j = 0; j < r; j++) {
                System.out.print(A[j][i] + " ");
            }
            System.out.println();
        }
        System.out.println("The OG matrix is:");
        for(int i = 0; i < c; i++) {
            for(int j = 0; j < r; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}