//Ленкина Владислава, ИВТ-25-1 (13 вариант)
//тесты для функции ArrayProduct.multiplyAbs

public class ArrayProductTest {

    static void check(double[] numbers, double expected, String name) {
        double actual = ArrayProduct.multiplyAbs(numbers);
        assert Math.abs(actual - expected) < 1e-6
                : name + " не прошёл: получено " + actual + ", ожидалось " + expected;
        System.out.println("ok: " + name);
    }

    public static void main(String[] args) {
        //обычные случаи
        check(new double[]{1, 2, 3}, 6.0, "[1,2,3] → 6");
        check(new double[]{-2, 3, -4}, 24.0, "[-2,3,-4] → 24");
        check(new double[]{2, 2, 2, 2}, 16.0, "[2,2,2,2] → 16");
        //крайние случаи
        check(new double[]{0, 5, 10}, 0.0, "[0,5,10] → 0");
        check(new double[]{-1}, 1.0, "[-1] → 1");
        check(new double[]{5}, 5.0, "[5] → 5");
        check(new double[]{-1, -1, -1, -1}, 1.0, "[-1,-1,-1,-1] → 1");
        //дробные
        check(new double[]{0.5, 2.0}, 1.0, "[0.5,2.0] → 1.0");

        //проверка исключений
        try {
            ArrayProduct.multiplyAbs(null);
            System.out.println("ошибка: null не отклонён");
        } catch (IllegalArgumentException e) {
            System.out.println("ok: null отклонён");
        }
        try {
            ArrayProduct.multiplyAbs(new double[]{});
            System.out.println("ошибка: пустой массив не отклонён");
        } catch (IllegalArgumentException e) {
            System.out.println("ok: пустой массив отклонён");
        }

        System.out.println("\nвсе тесты прошли");
    }
}