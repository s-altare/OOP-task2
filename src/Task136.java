//Ленкина Владислава, ИВТ-25-1 (13 вариант)
//Задача 136г: вычислить |a1| * |a2| * ... * |an|
//Аргументы командной строки:
//   java Task136              — ввод с клавиатуры
//   java Task136 input        — ввод с клавиатуры
//   java Task136 random N     — N случайных чисел
//   java Task136 file name    — чтение из текстового файла
//   java Task136 binary name  — чтение из бинарного файла
//   java Task136 --help       — справка

import java.io.IOException;
import java.util.Scanner;

//главный класс программы
public class Task136 {
    public static void main(String[] args) {
        //справка
        if (args.length > 0 && (args[0].equals("--help") || args[0].equals("help") || args[0].equals("-h"))) {
            printHelp();
            return;
        }

        double[] numbers; //массив чисел
        Scanner in = new Scanner(System.in); //для ввода с клавиатуры

        try {
            //ВЫБОР РЕЖИМА
            if (args.length == 0 || args[0].equals("input")) {
                //ввод с клавиатуры
                numbers = readFromKeyboard(in);
                System.out.println("\nВведённый массив:");
            } else if (args[0].equals("random")) {
                //random N — генерируем N случайных чисел
                //проверка: передан ли размер массива
                if (args.length < 2) {
                    System.out.println("Ошибка: укажите размер массива");
                    return;
                }
                //преобразуем строку args[1] в число
                int size = Integer.parseInt(args[1]);
                //проверка: размер должен быть положительным
                if (size <= 0) {
                    System.out.println("Ошибка: размер должен быть > 0");
                    return;
                }
                //создаём массив нужного размера
                numbers = new double[size];
                //заполняем случайными числами в диапазоне [-10, 10]
                ArrayHelper.fillRandom(numbers, -10, 10);
                System.out.println("Массив из " + size + " случайных чисел:");
            } else if (args[0].equals("file")) {
                //file name — чтение массива из текстового файла
                //проверка: передано ли имя файла
                if (args.length < 2) {
                    System.out.println("Ошибка: укажите имя файла");
                    return;
                }
                //args[1] — имя файла (например, "files/input.txt")
                //loadFromTextFile читает массив из файла
                numbers = ArrayHelper.loadFromTextFile(args[1]);
                System.out.println("Массив из файла " + args[1] + ":");
            } else if (args[0].equals("binary")) {
                //binary name — чтение массива из бинарного файла
                //проверка: передано ли имя файла
                if (args.length < 2) {
                    System.out.println("Ошибка: укажите имя файла");
                    return;
                }
                //args[1] — имя бинарного файла (например, "files/binary.dat")
                //loadFromBinaryFile читает массив из байтового файла
                numbers = ArrayHelper.loadFromBinaryFile(args[1]);
                System.out.println("Массив из бинарного файла " + args[1] + ":");
            }

            //если аргумент не совпал ни с одним режимом
            else {
                System.out.println("Неизвестный режим. Используйте --help");
                return;
            }

            //вывод массива
            ArrayHelper.printArray(numbers);

            //вычисление
            double result = ArrayProduct.multiplyAbs(numbers);
            System.out.println("\nПроизведение |a_i| = " + result);

            //сохранение в оба файла

            //параметры: numbers — массив, "files/output.txt" — путь к файлу
            ArrayHelper.saveToTextFile(numbers, "files/output.txt");
            //параметры: numbers — массив, "files/binary.dat" — путь к файлу
            ArrayHelper.saveToBinaryFile(numbers, "files/binary.dat");
            System.out.println("Массив сохранён в files/output.txt и files/binary.dat");
        }

        //обработка ошибок
        //если строка не преобразовалась в число (например, "abc")
        catch (NumberFormatException e) {
            System.out.println("Ошибка: '" + e.getMessage() + "' не число");
        }

        //если проблема с файлами (не найден, нет доступа, битый и т.п.)
        catch (IOException e) {
            System.out.println("Ошибка файла: " + e.getMessage());
        }

        //если данные некорректны (null, пустой массив, minValue > maxValue)
        //срабатывает при multiplyAbs, fillRandom, printArray
        catch (IllegalArgumentException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        }


        //закрываем Scanner, чтобы освободить ресурсы
        finally {
            in.close();
        }
    }


    //чтение массива с клавиатуры
    //параметр: Scanner in — объект для чтения ввода
    //возвращает: double[] — введённый массив
    private static double[] readFromKeyboard(Scanner in) {
        System.out.print("Введите размер массива: ");

        //проверка: пока введённое не является целым числом
        //если пользователь ввёл букву — просим снова
        while (!in.hasNextInt()) {
            System.out.println("Это не число! Попробуйте снова:");
            in.next();
        }
        int size = in.nextInt();

        //проверка: размер должен быть положительным
        //иначе массив не создать
        if (size <= 0) {
            throw new IllegalArgumentException("размер должен быть > 0");
        }

        double[] numbers = new double[size];
        System.out.println("Введите " + size + " чисел:");

        //цикл ввода каждого числа
        for (int i = 0; i < size; i++) {
            System.out.print("a[" + (i + 1) + "] = ");
            while (!in.hasNextDouble()) {
                System.out.println("Это не число! Попробуйте снова:");
                in.next();
            }
            numbers[i] = in.nextDouble();
        }
        return numbers;
    }

    //вывод справки
    private static void printHelp() {
        System.out.println("Использование:");
        System.out.println("  java Task136              — ввод с клавиатуры");
        System.out.println("  java Task136 input        — ввод с клавиатуры");
        System.out.println("  java Task136 random N     — N случайных чисел");
        System.out.println("  java Task136 file name    — чтение из текстового файла");
        System.out.println("  java Task136 binary name  — чтение из бинарного файла");
        System.out.println("  java Task136 --help       — эта справка");
    }
}