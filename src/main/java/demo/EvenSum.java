package demo;

/**
 * Chương trình mẫu cho bài tập kiểm thử: tính tổng các số chẵn trong một mảng.
 * Có 1 vòng lặp (for) và 1 lệnh rẽ nhánh (if).
 */
public class EvenSum {

    public static int sumEven(int[] numbers) {
        int sum = 0;                              // (1)
        for (int i = 0; i < numbers.length; i++) { // (2) vòng lặp
            if (numbers[i] % 2 == 0) {             // (3) rẽ nhánh
                sum += numbers[i];                 // (4)
            }
        }
        return sum;                                // (5)
    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5, 6};
        System.out.println("Tong cac so chan = " + sumEven(data));
    }
}
