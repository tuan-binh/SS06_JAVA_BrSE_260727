import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DemoRegex {
    public static void main(String[] args) {
        // BÀI TOÁN:
        // KIểm tra chuỗi nhập vào có giống định dạng là SP001, SO002, SP003
        // ==> REGEX = SP[0-9]{3}

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào chuỗi cần kiểm tra: ");
        String input = sc.nextLine();

//        Pattern pattern = Pattern.compile("SP[0-9]{3}");
//        Matcher matcher = pattern.matcher(input);
//        boolean result = matcher.matches();
//        if(result) {
//            System.out.println("Đã khớp");
//        } else {
//            System.err.println("Không khớp");
//        }

        String regexEmail = "[a-zA-Z0-9]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}";

        // Compile chuỗi regex sang đối tượng Pattern
        Pattern patternEmail = Pattern.compile(regexEmail);
        // Matcher kiểm tra chuỗi vừa nhập vào có khớp hay không
        Matcher matcher1 = patternEmail.matcher(input);
        // Kịch hoạt chạy regex và trả về kết quả
        boolean result1 = matcher1.matches();
        if(result1) {
            System.out.println("Đã khớp");
        } else {
            System.err.println("Không khớp");
        }
    }
}
