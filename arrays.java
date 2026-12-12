package Day5;

public class arrays {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        numbers[2] = 10; // Modifying the value at index 2
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}