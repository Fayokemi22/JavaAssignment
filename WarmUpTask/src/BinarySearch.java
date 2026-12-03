public class BinarySearch {
    public static int binarySearch(int[] array, int target) {

        for (int count = 0; count < array.length; count++) {

            if (array[count] == target) {
                return count;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] array = {1, 3, 5, 6};
        int target = 5;

        int index = binarySearch(array, target);

        if (index == -1) {
            System.out.println("Element Targeted not found");
        } else {
            System.out.println("Element found at index " + index);
        }
    }
}
