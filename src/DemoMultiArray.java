import java.util.Scanner;

public class DemoMultiArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Cách khởi tạo:
        // Cú pháp: int[][] arrayName = new int[ số hàng ][ số cột ]
        int[][] matrix = new int[3][3];
        // [ [1,2,3] , [4,5,6] , [7,8,9] ]

        // Khởi tạo có giá trị
        // Cú pháp: int[][] arrayName = { {1,2,3}, {4,5,6}, {7,8,9} }
        int[][] sudoku = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        System.out.println(sudoku[1][2]);

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.println("Nhập giá trị: ");
                matrix[i][j] = Integer.parseInt(sc.nextLine());
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < sudoku.length; i++) {
            for (int j = 0; j < sudoku[i].length; j++) {
                System.out.println("sudoku["+i+"]["+j+"] = "+sudoku[i][j]);
            }
//            System.out.println();
        }

    }
}
