package demo;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Issue #1 - Phủ tất cả các lệnh (statement coverage).
 *
 * Các lệnh trong sumEven:
 *   (1) int sum = 0;
 *   (2) for (...)          - khởi tạo, kiểm tra điều kiện, tăng i
 *   (3) if (numbers[i] % 2 == 0)
 *   (4) sum += numbers[i];
 *   (5) return sum;
 *
 * Mảng {1, 2, 3, 4} có cả số lẻ và số chẵn nên đi qua cả 5 lệnh,
 * đạt 100% phủ lệnh chỉ với một ca kiểm thử.
 */
public class EvenSumStatementCoverageTest {

    @Test
    public void sumEven_mixedArray_coversAllStatements() {
        int[] input = {1, 2, 3, 4};
        assertEquals(6, EvenSum.sumEven(input));
    }
}
