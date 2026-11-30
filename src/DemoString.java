public class DemoString {
    public static void main(String[] args) {
        // khởi tại kiểu nguyên thủy
        String str1 = "hello";
        String str2 = "hello";

        System.out.println(str1 == str2);


        // khởi tạo kiểu đối tượng
        String str3 = new String("world");
        String str4 = new String("world");

        System.out.println(str3.equals(str4));


        // Note String là đối tượng immutable là bất biến không thể thay đổi được
        // Kể cả tạo ra giá trị cộng chuỗi với nhau thì nó cũng tạo ra một vùng nhớ ko làm thay đổi cái cũ
        System.out.println("a".compareTo("A"));

        String myStr = "Hello everyone";
        System.out.println(myStr.contains("k"));
        System.out.println(myStr.substring(6,9));
        System.out.println(myStr.substring(6));

        StringBuilder s = new StringBuilder("Hello World!");
        System.out.println(s);

    }
}
