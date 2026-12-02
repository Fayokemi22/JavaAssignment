import java.util.Arrays;
public class BinarySearch {
    public static void main(String[] args) {
        int[] array = {1,3,5,7,9};
        int target = 7;
//        for (int count = 0; count < array.length; count++) {
//            array[count] = count;
//
//        }
//        int index = Arrays.binarySearch(array, target);
        int index =binarySearch(array, target);

        if (index == -1) {

            System.out.println("target not found");
        } else {

            System.out.println("Elementfound at index " + index);
        }
    }
    private static int binarySearch(int[] array, int target) {
        int low = 0;
        int high = array.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            int value = array[middle];
            System.out.println("middle "+ value);
            if(value<target)
                low = middle + 1;
            else if(value>target)
                high = middle - 1;
            else
                return middle;

        }
        return -1;
    }

}