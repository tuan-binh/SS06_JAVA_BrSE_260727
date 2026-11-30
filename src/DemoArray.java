import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class DemoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 3 cách khởi tạo mảng
        // 1. khởi tạo nhưng không có giá trị
        // Cú pháp: DataType[] arrayName = new DataType[ số lượng phần tử ]
        int[] scores = new int[5];

        // 2. khởi tạo có giá trị
        // Cú pháp: DataType[] arrayName = { giá trị 1, giá trị 2, giá trị 3... }
        int[] points = {1, 2, 3, 4, 5};

        // 3. optional
        // Cú pháp: DataType[] arrayName = new DataType[ ]{ giá trị 1, giá trị 2,... }
        int[] array = new int[]{1,2,3,4,5};

        // truy cập phần tử trong mảng
        // Cú pháp: arrayName[index]
//        System.out.println(points[3]); // Lưu ý trong java chặt trẽ khi truy cập ngoài chỉ mục của mảng sẽ lỗi

        // Duyệt mảng
//        for (int i = 0; i < points.length; i++) {
//            System.out.println(points[i]);
//        }

        // làm sao để thêm cuối
        // Bài toán bảo lưu trữ 100 đầu điểm
//        int[] arrayScore = new int[100];
//        int current = 0;
//
//        // Bài toán nhập 5 đầu tiền vào
//        for (int i = 0; i < 5; i++) {
//            System.out.println("Nhập vào điểm: ");
//            int myScore = sc.nextInt();
//            arrayScore[current] = myScore;
//            current++;
//        }
//
//        // in ra thông tin
//        for (int i = 0; i < current; i++) {
//            System.out.println(arrayScore[i]);
//        }
//
//        // làm sao để xóa vị trí
//        System.out.println("Nhập vị trí (index) muốn xóa: ");
//        int indexDelete = sc.nextInt();
//
//        for (int i = indexDelete; i < current - 1; i++) {
//            arrayScore[i] = arrayScore[i + 1];
//        }
//
//        arrayScore[current - 1] = 0;
//        current--;
//
//        // in ra thông tin
//        for (int i = 0; i < current; i++) {
//            System.out.println(arrayScore[i]);
//        }


        // Bài toán:
        // Cho mảng số nhập từ bàn phím 5 phần tử vào mảng
        // Hiển thị ra các số chẵn


        // Khai báo mảng
        int[] numbers = new int[5];
        int currentNumbers = 0;

        // Nhập 5 giá trị
        for (int i = 0; i < 5; i++) {
            System.out.println("Nhập giá trị phần tử vào mảng: ");
            // Giải quyết nuốt dòng trong java
            // Cứ nhập giá khác chuỗi nào thì đều nhập chuỗi và ép kiểu về
//            Double.parseDouble();
//            Boolean.parseBoolean();
//            Float.parseFloat();
            int value = Integer.parseInt(sc.nextLine());
            numbers[currentNumbers] = value;
            currentNumbers++;
        }

        // In mảng ra
        for (int i = 0; i < currentNumbers; i++) {
            if (numbers[i] % 2 == 0) {
                System.out.println(numbers[i]);
            }
        }


    }
}