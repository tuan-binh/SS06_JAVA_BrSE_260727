public class DemoBinarySearch {
    public static void main(String[] args) {
        int[] numbers = {1,3,4,6,7,8,9};
        int search = 4;

        int low = 0;
        int high = numbers.length - 1;

        int foundIndex = -1;

        while (low <= high) {
//            int mid = low + high / 2; // Có thể sai
             int mid = low + (high - low) / 2;

            // Kiểm tra tại vị trí mid
            if(numbers[mid] == search) {
                foundIndex = mid;
                break;
            } else if (numbers[mid] > search) {
                // so sánh giá trị tại mid với số cần tìm kiếm
                high = mid - 1;
            } else if (numbers[mid] < search) {
                low = mid + 1;
            }
        }

        if(foundIndex == -1) {
            System.out.println("Không tìm thấy");
        } else {
            System.out.println("Vị trí nằm ở "+foundIndex);
        }

    }
}
