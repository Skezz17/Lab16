import java.util.Arrays;

public class Self {
    // Считает все вхождения ключа в массиве, сортировка не требуется.
    public static int countKey(int[] array, int key) {
        int count = 0;
        for (int value : array) {
            if (value == key) {
                count++;
            }
        }
        return count;
    }

    // Возвращает индекс первого вхождения ключа или -1.
    public static int firstKey(int[] array, int key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] array = {2, 7, 2, -1, 2};
        System.out.println("Array: " + Arrays.toString(array));
        int[] keys = {2, 7, 9};
        for (int key : keys) {
            System.out.printf("key=%d: count=%d, firstIndex=%d%n",
                    key, countKey(array, key), firstKey(array, key));
        }

        // Собственный граничный тест: пустой массив.
        int[] empty = {};
        System.out.println("Empty array, key=2: count=" + countKey(empty, 2)
                + ", firstIndex=" + firstKey(empty, 2));
    }
}
