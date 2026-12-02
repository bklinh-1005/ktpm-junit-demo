package demo;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Issue #2 - Phủ tất cả các đường đi (path coverage).
 *
 * Đồ thị luồng điều khiển của sumEven:
 *   (1) sum = 0 -> (2) kiểm tra i < length
 *       - sai : -> (5) return
 *       - đúng: -> (3) kiểm tra chẵn
 *                    - sai : -> tăng i -> (2)
 *                    - đúng: -> (4) sum += ... -> tăng i -> (2)
 *
 * Vì có vòng lặp nên số đường đi là vô hạn; ta xét vòng lặp chạy
 * 0, 1 và 2 lần, kết hợp với mọi lựa chọn của nhánh if (L = lẻ, C = chẵn):
 *
 *   P1: 0 lần lặp
 *   P2: 1 lần lặp  - L
 *   P3: 1 lần lặp  - C
 *   P4: 2 lần lặp  - L, L
 *   P5: 2 lần lặp  - L, C
 *   P6: 2 lần lặp  - C, L
 *   P7: 2 lần lặp  - C, C
 */
public class EvenSumPathCoverageTest {

    @Test
    public void p1_emptyArray_loopNeverRuns() {
        assertEquals(0, EvenSum.sumEven(new int[] {}));
    }

    @Test
    public void p2_oneOddElement() {
        assertEquals(0, EvenSum.sumEven(new int[] {3}));
    }

    @Test
    public void p3_oneEvenElement() {
        assertEquals(4, EvenSum.sumEven(new int[] {4}));
    }

    @Test
    public void p4_odd_odd() {
        assertEquals(0, EvenSum.sumEven(new int[] {1, 3}));
    }

    @Test
    public void p5_odd_even() {
        assertEquals(2, EvenSum.sumEven(new int[] {1, 2}));
    }

    @Test
    public void p6_even_odd() {
        assertEquals(2, EvenSum.sumEven(new int[] {2, 1}));
    }

    @Test
    public void p7_even_even() {
        assertEquals(6, EvenSum.sumEven(new int[] {2, 4}));
    }
}
