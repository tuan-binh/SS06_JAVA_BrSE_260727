import java.util.Scanner;

public class DemoSort {
    public static void main(String[] args) {
//        int[] numbers = {7,4,2,3,1};
//
//        System.out.println("Trước khi sắp xếp");
//        for (int i = 0; i < numbers.length; i++) {
//            System.out.print(numbers[i] + " ");
//        }
//
//        for (int i = 0; i < numbers.length - 1; i++) {
//            for (int j = 0; j < numbers.length - 1 - i; j++) {
//                if(numbers[j] > numbers[j + 1]) {
//                    int temp = numbers[j];
//                    numbers[j] = numbers[j + 1];
//                    numbers[j + 1] = temp;
//                }
//            }
//        }
//
//        System.out.println("\nSau khi sắp xếp");
//        for (int i = 0; i < numbers.length; i++) {
//            System.out.print(numbers[i] + " ");
//        }

        // BÀI TOÁN:
        // Nhập một mảng 7 phần tử
        // Tìm kiếm tuyến tính giá trị nhập vào từ bàn phím
        // Sắp xếp giảm dần
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[7];
        int current = 0;

        for (int i = 0; i < 7; i++) {
            System.out.println("Nhập vào giá trị: ");
            int value = sc.nextInt();
            numbers[current] = value;
            current++;
        }
        // Yêu cầu tìm kiếm tuyến tính
        System.out.println("Nhập giá trị muốn tìm kiếm: ");
        int search = sc.nextInt();

        int foundIndex = -1;

        for (int i = 0; i < current; i++) {
            if (numbers[i] == search) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex == -1) {
            System.err.println("Không tìm thấy");
        } else {
            System.out.println("Vị trí tìm được là " + foundIndex);
        }

        // sắp xếp giảm dần:
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - 1 - i; j++) {
                if(numbers[j] < numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        // hiẻn thị ra màn hình
        for (int i = 0; i < current; i++) {
            System.out.print(numbers[i] + " ");
        }


    }
}
