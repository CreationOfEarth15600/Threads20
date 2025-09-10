/*
Задача 1:
Пользователь вводит с клавиатуры значение в массив. После чего запускаются два
потока. Первый поток находит максимум в массиве, второй — минимум. Результаты
вычислений возвращаются в метод main().
Задача 2:
Сортировка массива цифр в нескольких потоках различными алгоритмами:
 сортировка вставками;
 сортировка выбором;
 сортировка пузырьком.
Каждый вид сортировки должен запускаться в отдельном потоке. После вывести
результат отсортированных массивов в консоль.
 */
import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();
        if (size == 0) {
            System.out.println("Size can't be 0!");
            return;
        }

        int[] array = new int[size];

        System.out.println("Enter Array Elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }

        MinFinder minFinder = new MinFinder(array);
        MaxFinder maxFinder = new MaxFinder(array);
        minFinder.start();
        maxFinder.start();

        minFinder.join();
        maxFinder.join();
        System.out.println("Minimum: " + minFinder.getResult());
        System.out.println("Maximum: " + maxFinder.getResult());

        scanner.close();
    }
}

/* Task 2
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the array size ");
        int size = scanner.nextInt();

        int[] originalArray = generateRandomArray(size);
        System.out.println("Source array: " + Arrays.toString(originalArray));
        int[] arrayForInsertion = Arrays.copyOf(originalArray, originalArray.length);
        int[] arrayForSelection = Arrays.copyOf(originalArray, originalArray.length);
        int[] arrayForBubble = Arrays.copyOf(originalArray, originalArray.length);

        Thread insertionThread = new Thread(new InsertionSort(arrayForInsertion), "InsertionSort");
        Thread selectionThread = new Thread(new SelectionSort(arrayForSelection), "SelectionSort");
        Thread bubbleThread = new Thread(new BubbleSort(arrayForBubble), "BubbleSort");

        insertionThread.start();
        selectionThread.start();
        bubbleThread.start();

        insertionThread.join();
        selectionThread.join();
        bubbleThread.join();

        System.out.println("Insertion sort: " + Arrays.toString(arrayForInsertion));
        System.out.println("Sorting by selection:   " + Arrays.toString(arrayForSelection));
        System.out.println("Bubble sort: " + Arrays.toString(arrayForBubble));

        scanner.close();
    }

    private static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100);
        }
        return array;
    }
}
 */
