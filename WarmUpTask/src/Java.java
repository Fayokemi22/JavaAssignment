public class Java {

    public static int number(int[] numbers) {
        int largest = 0;
        int secondLargest = 0;

        for (int count = 0; count < numbers.length; count++) {

            if (numbers[count] > largest) {
                secondLargest = largest;
                largest = numbers[count];

            } else if (numbers[count] > secondLargest && numbers[count] < largest) {
                secondLargest = numbers[count];
            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 9, 2, 9, 7};
        int[] secondNumber = {5, 5, 5};
        int[] thirdNumber = {1,2};

        System.out.println("Second Largest is: " + number(numbers));
        System.out.println("The Second Largest is: " + number(secondNumber));
        System.out.println("Second Largest is: " + number(thirdNumber));
    }
}