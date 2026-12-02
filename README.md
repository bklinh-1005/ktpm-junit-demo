# ktpm-junit-demo

Bài tập môn **Đánh giá và kiểm định chất lượng phần mềm**: viết chương trình Java có vòng lặp và lệnh rẽ nhánh, sau đó viết các ca kiểm thử JUnit để đạt độ phủ lệnh và độ phủ đường đi.

## Chương trình

`src/main/java/demo/EvenSum.java` có phương thức `sumEven(int[] numbers)` tính tổng các số chẵn trong một mảng:

```java
public static int sumEven(int[] numbers) {
    int sum = 0;                                // (1)
    for (int i = 0; i < numbers.length; i++) {  // (2) vòng lặp
        if (numbers[i] % 2 == 0) {              // (3) rẽ nhánh
            sum += numbers[i];                  // (4)
        }
    }
    return sum;                                 // (5)
}
```

Phương thức `main` chạy thử với mảng `{1, 2, 3, 4, 5, 6}` và in ra `Tong cac so chan = 12`.

## Kiểm thử

Các ca kiểm thử dùng JUnit 4, nằm trong `src/test/java/demo/`.

### Issue #1 – Phủ tất cả các lệnh (statement coverage)

File: `EvenSumStatementCoverageTest.java`

Chỉ cần 1 ca kiểm thử với mảng có cả số lẻ và số chẵn để đi qua cả 5 lệnh:

| Ca kiểm thử | Đầu vào | Kết quả mong đợi |
|---|---|---|
| `sumEven_mixedArray_coversAllStatements` | `{1, 2, 3, 4}` | `6` |

### Issue #2 – Phủ tất cả các đường đi (path coverage)

File: `EvenSumPathCoverageTest.java`

Vì có vòng lặp nên số đường đi là vô hạn. Các ca kiểm thử xét vòng lặp chạy 0, 1 và 2 lần, kết hợp với mọi kết quả của nhánh `if` (L = số lẻ, C = số chẵn):

| Đường đi | Mô tả | Đầu vào | Kết quả mong đợi |
|---|---|---|---|
| P1 | 0 lần lặp | `{}` | `0` |
| P2 | 1 lần lặp, L | `{3}` | `0` |
| P3 | 1 lần lặp, C | `{4}` | `4` |
| P4 | 2 lần lặp, L – L | `{1, 3}` | `0` |
| P5 | 2 lần lặp, L – C | `{1, 2}` | `2` |
| P6 | 2 lần lặp, C – L | `{2, 1}` | `2` |
| P7 | 2 lần lặp, C – C | `{2, 4}` | `6` |

## Cách chạy

Yêu cầu: JDK 17 trở lên và Maven.

```
mvn test
```

Báo cáo độ phủ do JaCoCo sinh ra nằm ở `target/site/jacoco/index.html`.

## Lịch sử commit

1. Thêm chương trình `EvenSum` có vòng lặp và lệnh rẽ nhánh.
2. Thêm kiểm thử phủ lệnh (closes #1).
3. Thêm kiểm thử phủ đường đi (closes #2).
