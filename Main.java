import java.util.Arrays;

public class Main {
    // Линейный поиск: проверяем элементы по очереди.
    // Возвращаем индекс первого совпадения или -1, если элемента нет.
    public static int linear(int[] array, int key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                return i;
            }
        }
        return -1;
    }

    // Двоичный поиск работает только в отсортированном массиве.
    public static int binary(int[] array, int key) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == key) {
                return mid;
            }
            if (array[mid] < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] array = {-4, -1, 2, 6, 9};
        System.out.println("Array: " + Arrays.toString(array));
        for (int key = 2; key <= 3; key++) {
            System.out.printf("%d: linear=%d, binary=%d%n",
                    key, linear(array, key), binary(array, key));
        }

        // Дополнительные проверки границ и пустого массива.
        System.out.println("-4: linear=" + linear(array, -4)
                + ", binary=" + binary(array, -4));
        System.out.println("9: linear=" + linear(array, 9)
                + ", binary=" + binary(array, 9));
        int[] empty = {};
        System.out.println("Empty array, key=1: linear=" + linear(empty, 1)
                + ", binary=" + binary(empty, 1));
    }
}
