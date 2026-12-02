import java.util.Arrays;
public class DuplicateNumbers {
    public static int duplicateNumbers(int[] number) {
        for (int count = 0; count < number.length; count++) {
            for (int counter = count + 1; counter < number.length; counter++) {
                if (number[counter] == number[counter]) {
                    return counter;
                }

            }

        }
        return -1;
    }
        public static void main(String[] args) {
int [] doubleNumber = {1, 1, 2, 3, 3, 3, 4};
System.out.println(Arrays.toString(doubleNumber));

    }
}

//    public static void main(String[] args) {
//        DuplicateNumbers d = new DuplicateNumbers();
//    }
//}
