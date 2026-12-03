import java.util.Arrays;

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
//    q4
    public static int removeDuplicates(int[] numbers) {
        int count = 1;

        for (int index = 1; index < numbers.length; index++) {

            if (numbers[index] != numbers[index - 1]) {
                count++;
            }
        }

        return count;
    }


//    q6

    public static int[] twoSum(int[] numbers, int target) {

        for (int index = 0; index < numbers.length; index++) {

            for (int count = index + 1; count < numbers.length; count++) {

                if (numbers[index] + numbers[count] == target) {
                    return new int[]{index, count};
                }
            }
        }

        return new int[]{};
    }

//    q 13

    public static int[] moveZeros(int[] numbers) {

        int index = 0;

        for (int count = 0; count < numbers.length; count++) {

            if (numbers[count] != 0) {
                numbers[index] = numbers[count];
                index++;
            }
        }

                while (index < numbers.length) {
            numbers[index] = 0;
            index++;
        }

        return numbers;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 9, 2, 9, 7};
        int[] secondNumber = {5, 5, 5};
        int[] thirdNumber = {1,2};

//        q4 Remove duplicates
        int [] doubleNumber = {1, 1, 2, 3, 3, 3, 4};

//        q6 Two Sum
        int[] twoSumNumbers = {2, 7, 11, 15};

        int[] result = twoSum(twoSumNumbers, 9);

//        q 13
        int[] extremeEnd = {0, 1, 0, 3, 12};

        int[] results = moveZeros(extremeEnd);

        System.out.println("Second Largest is: " + number(numbers));
        System.out.println("The Second Largest is: " + number(secondNumber));
        System.out.println("Second Largest is: " + number(thirdNumber));

//        q4
        System.out.println("duplicate removed : " + removeDuplicates(doubleNumber));
//       q6
        System.out.println("Two Sum: " + Arrays.toString(result));

//        q 13

        System.out.println("After moving zeros: " + Arrays.toString(results));
    }
}


