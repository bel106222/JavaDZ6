/*
Задание 1
Пользователь вводит с клавиатуры пути к двум текстовым файла.
Программа должна проверить совпадают ли их строки. Если нет,
то вывести несовпадающую строку из каждого файла.
Задание 2
Пользователь с клавиатуры вводит путь к файлу. Программа должна
найти длину самой длинной строки. После работы программы на
экран отображается полученное число и сама строка.
Задание 3
В файле на разных строках находятся элементы массивов целых.
Первая строка содержит элементы первого массива, вторая второго
и так далее. Например:
1 23 43 9
6 33 77 88
Необходимо загрузить данные из файла в разные массивы, показать
каждый массив на экран, показать максимум и минимум в каждом
массиве, сумму элементов каждого массива. Также нужно
отобразить максимум и минимум среди всех массивов, а также общую
сумму всех массивов.
Задание 4
Пользователь с клавиатуры вводит путь к файлу и массив целых.
Необходимо сохранить исходный массив в первой строке файла,
четные значения из массива во второй строке файла, нечетные в
третьей, перевернутый массив в четвертой.
Задание 5
Напишите информационную систему «Корпорация».
Программа должна обеспечивать:
- ввод данных;
- редактирование данных сотрудника корпорации;
- удаление сотрудника корпорации;
- поиск сотрудника корпорации по фамилии;
- вывод информации обо всех сотрудниках, указанного возраста,
или фамилия которых начинается на указанную букву;
Организуйте возможность сохранения найденной информации в файл.
Также весь список сотрудников корпорации сохраняется в файл
(при выходе из программы автоматически, в процессе исполнения
программы по команде пользователя). При старте программы
происходит загрузка списка сотрудников корпорации из
указанного пользователем файла.
*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Задание 1:");
        CompareFiles();
        System.out.println("Задание 2:");
        maxLength();
        System.out.println("Задание 3:");
        intArrays();

        scanner.close();
    }

    public static void CompareFiles(){
        System.out.print("Введите путь к первому файлу:>");
        //String file1 = scanner.nextLine();
        String file1 = "text1.txt";
        System.out.println(file1);

        System.out.print("Введите путь ко второму файлу:>");
        //String file2 = scanner.nextLine();
        String file2 = "text2.txt";
        System.out.println(file2);

        try {
            List<String> lines1 = readLines(file1);
            List<String> lines2 = readLines(file2);
            compareLines(lines1, lines2);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }
    private static List<String> readLines(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }
    private static void compareLines(List<String> lines1, List<String> lines2) {
        int maxLength = Math.max(lines1.size(), lines2.size());

        for (int i = 0; i < maxLength; i++) {
            String line1 = i < lines1.size() ? lines1.get(i) : null;
            String line2 = i < lines2.size() ? lines2.get(i) : null;

            if (!Objects.equals(line1, line2)) {
                System.out.println("Несовпадение в строке " + (i + 1) + ":");
                System.out.println("Файл 1: " + (line1 != null ? line1 : "<конец файла>"));
                System.out.println("Файл 2: " + (line2 != null ? line2 : "<конец файла>"));
                System.out.println();
            }
        }
    }
    public static void maxLength(){
        System.out.print("Введите путь к файлу:>");
        //String file = scanner.nextLine();
        String file = "text2.txt";
        System.out.println(file);

        try {
            List<String> lines = readLines(file);
            System.out.println(lineCounter(lines));
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }
    private static String lineCounter(List<String> lines) {
        int max = 0;
        String str = null;
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).length()>max){
                max = lines.get(i).length();
                str = lines.get(i);
            }
        }
        return "Самая длинная строка - \"" + str + "\", а символов в ней " + max;
    }
    private static void intArrays(){
        String file = "arrays.txt";
        try {
            System.out.println("Считываем данные из файла " + file);
            List<String> lines = readLines(file);
            analizeArrays(createArrays(lines));
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }

    }
    private static List<ArrayInfo> createArrays(List<String> lines){

        List<ArrayInfo> arrays = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            // 1. Разбиваем строку по пробелам
            String[] stringNumbers = lines.get(i).split(" ");
            // 2. Создаем массив для целых чисел
            int[] numbers = new int[stringNumbers.length];
            // 3. Преобразуем строки в числа
            for (int j = 0; j < stringNumbers.length; j++) {
                numbers[j] = Integer.parseInt(stringNumbers[j]);
            }
            // 4. Добавляем массив в список объектов
            arrays.add(new ArrayInfo(numbers));
        }
        for (ArrayInfo array : arrays) {
            System.out.println(array.toString());
        }
        return arrays;
    }
    private static void analizeArrays(List<ArrayInfo> arrays){
        int min = arrays.get(0).getMin();
        int max = arrays.get(0).getMax();
        int sum = 0;
        for (ArrayInfo array : arrays){
            min = (min > array.getMin()) ? array.getMin() : min;
            max = (max < array.getMax()) ? array.getMax() : max;
            sum += array.getSum();
        }
        System.out.println( "Результаты:" +
                            "\nминимум во всех массивах " + min +
                            "\nмаксимум во всех массивах " + max +
                            "\nсумма всех элементов всех массивов " + sum);
    }
}