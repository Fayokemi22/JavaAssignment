import java.util.Arrays;
public class ArrayOfNumbers {
    public static void main(String[] args) {

        int[] numbers = {3, 5, 2, 6};
        System.out.print(Arrays.toString(Solution(numbers)));

    }

    public static int[] Solution(int[] numbers) {

        for (int index = 0; index < numbers.length; index++) {
            for (int inner = index + 1; inner < numbers.length; inner++) {
                int temp = numbers[index];
                if (numbers[index] > numbers[inner]) {
                    numbers[index] = numbers[inner];
                    numbers[inner] = temp;
                }
            }
        }
        for (int number = 0; number < numbers[inner]; number++) {
            int[] counter = new int[]{numbers[number] * numbers[number]};
        }
        return counter;
    }
}

