//Ленкина Владислава, ИВТ-25-1 (13 вариант)
//модуль ArrayProduct — вычисление произведения модулей элементов массива

public class ArrayProduct {

    //вычисляет произведение модулей всех элементов массива
    //параметр: double[] numbers — массив
    //возвращает: double — произведение |a_i|
    public static double multiplyAbs(double[] numbers) {

        //проверка: массив не должен быть null
        //если null — нельзя обратиться к numbers.length
        if (numbers == null) {
            throw new IllegalArgumentException("массив не может быть null");
        }

        //проверка: массив не должен быть пустым
        //произведение пустого множества математически = 1,
        //но по задаче нужен хотя бы один элемент
        if (numbers.length == 0) {
            throw new IllegalArgumentException("массив не может быть пустым");
        }

        double result = 1.0;

        //проходим по всем элементам массива (foreach)
        //value — текущий элемент (по очереди)
        for (double value : numbers) {
            result *= Math.abs(value);
        }

        return result;
    }
}