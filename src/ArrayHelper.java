//Ленкина Владислава, ИВТ-25-1 (13 вариант)
//модуль ArrayHelper — утилиты для работы с массивами:
//заполнение случайными, вывод, запись/чтение текстовых и бинарных файлов

import java.io.*;
import java.util.Random;

//класс с функциями для массивов
public class ArrayHelper {

    //заполнение массива случайными числами в диапазоне [minValue, maxValue]
    //параметры: double[] numbers — массив
    //           double minValue, double maxValue — границы диапазона
    //бросает IllegalArgumentException, если minValue > maxValue или массив null
    public static void fillRandom(double[] numbers, double minValue, double maxValue) {
        if (numbers == null) {
            throw new IllegalArgumentException("массив не может быть null");
        }
        if (minValue > maxValue) {
            throw new IllegalArgumentException("minValue не может быть больше maxValue");
        }
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = minValue + random.nextDouble() * (maxValue - minValue);
        }
    }

    //вывод массива на экран по 10 элементов в строке
    //параметр: double[] numbers — массив
    //бросает IllegalArgumentException, если массив null
    public static void printArray(double[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("массив не может быть null");
        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.printf("%9.3f ", numbers[i]);
            //каждые 10 элементов — переход на новую строку
            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
        //если последняя строка неполная — тоже переход
        if (numbers.length % 10 != 0) {
            System.out.println();
        }
    }

    //запись массива в текстовый файл
    //параметры: double[] numbers — массив, String fileName — имя файла
    //бросает IllegalArgumentException (массив null) и IOException (ошибка файла)
    public static void saveToTextFile(double[] numbers, String fileName) throws IOException {
        if (numbers == null) {
            throw new IllegalArgumentException("массив не может быть null");
        }

        //new FileWriter(fileName) — открываем файл для записи
        //   (если файла нет — создастся, если есть — ПЕРЕЗАПИШЕТСЯ)
        //new PrintWriter(...) — обёртка с методами print/println
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            //первая строка — размер массива
            writer.println(numbers.length);
            //каждое число на новой строке
            //for (double value : numbers) — проходим по всем элементам
            for (double value : numbers) {
                writer.println(value);
            }
        }
    }

    //чтение массива из текстового файла (произвольное количество данных)
    //параметр: String fileName — имя файла
    //возвращает: double[] — прочитанный массив
    //бросает IOException при ошибке файла или недостатке данных
    public static double[] loadFromTextFile(String fileName) throws IOException {

        //new FileReader(fileName) — открывает файл для чтения символов
        //new BufferedReader(...) — оборачивает для быстрого чтения строками
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            //читаем первую строку — размер
            String firstLine = reader.readLine();

            //проверка: если файл пустой — данных нет
            if (firstLine == null) {
                throw new IOException("файл пустой");
            }

            //преобразуем строку в число
            int size = Integer.parseInt(firstLine.trim());

            //проверка: размер не может быть отрицательным
            if (size < 0) {
                throw new IOException("некорректный размер массива");
            }

            //читаем size чисел (по 1 на строке)
            double[] numbers = new double[size];
            for (int i = 0; i < size; i++) {
                String line = reader.readLine();

                //если строка закончилась, а чисел не хватает — ошибка
                if (line == null) {
                    throw new IOException("недостаточно данных в файле");
                }
                //преобразуем строку в double и кладём в массив
                numbers[i] = Double.parseDouble(line.trim());
            }
            return numbers;
        }
    }

    //запись массива в бинарный файл (бонус)
    //параметры: double[] numbers — массив, String fileName — имя файла
    //бросает IllegalArgumentException (массив null) и IOException (ошибка файла)
    public static void saveToBinaryFile(double[] numbers, String fileName) throws IOException {
        if (numbers == null) {
            throw new IllegalArgumentException("массив не может быть null");
        }

        //new FileOutputStream(fileName) — открывает БАЙТОВЫЙ поток записи
        //new BufferedOutputStream(...) — буферизация (быстрее)
        //new DataOutputStream(...) — умеет писать числа (int, double)
        try (DataOutputStream output = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(fileName)))) {
            output.writeInt(numbers.length); //размер (4 байта)
            //для 5 элементов: байты 00 00 00 05

            for (double value : numbers) {
                output.writeDouble(value); //каждое число (8 байт)
                //пишем каждое число как double (8 байт)
                //double = 8 байт по стандарту IEEE 754
            }
        }
    }

    //чтение массива из бинарного файла (бонус)
    //параметр: String fileName — имя файла
    //возвращает: double[] — прочитанный массив
    //бросает IOException при ошибке файла
    public static double[] loadFromBinaryFile(String fileName) throws IOException {

        //new FileInputStream(fileName) — открывает БАЙТОВЫЙ поток чтения
        //new BufferedInputStream(...) — буферизация
        //new DataInputStream(...) — умеет читать числа (int, double)
        try (DataInputStream input = new DataInputStream(
                new BufferedInputStream(new FileInputStream(fileName)))) {
            int size = input.readInt(); //читаем размер

            //проверка: размер не может быть отрицательным
            if (size < 0) {
                throw new IOException("некорректный размер массива");
            }
            double[] numbers = new double[size];

            //читаем size чисел — по 8 байт каждое
            for (int i = 0; i < size; i++) {
                numbers[i] = input.readDouble(); //каждое число
            }
            return numbers;
        }
    }
}