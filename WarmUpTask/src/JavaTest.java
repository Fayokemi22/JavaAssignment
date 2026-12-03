import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class JavaTest {
//    Java java;
//
//    @BeforeEach
//    public void setup() {
//        java = new Java();
//    }

    @Test
    void testForTheSecondLargestNumber() {
        int[] numbers = {4, 9, 2, 9, 7};
        assertEquals("Second Largest is" + 7, "Second Largest is" + Java.number(numbers));
    }

    @Test
    void testForThe2ndLargestNumber() {
        int[] secondNumber = {5, 5, 5};
        assertEquals("The Second Largest is: " + 0, "The Second Largest is: " + Java.number(secondNumber));
    }

    @Test
    void testForTheSecondsLargestNumber() {
        int[] thirdNumber = {1, 2};
        assertEquals("Second Largest is: " + 1, "Second Largest is: " + Java.number(thirdNumber));

    }

    @Test
    void testThatDuplicateNumberCanBeRemovedAndCount() {
        int[] doubleNumber = {1, 1, 2, 3, 3, 3, 4};
        assertEquals("duplicate removed : " + 4, "duplicate removed : " + Java.removeDuplicates(doubleNumber));

    }

    @Test
    void testForTwoSums() {
        int[] twoSum = {2, 7, 11, 15};

        int[] result = Java.twoSum(twoSum, 9);

        assertArrayEquals(new int[]{0, 1}, result);
    }

    @Test
    void testThatAllZeroShouldBeMovedToTheExtremeEnd(){
        int [] extremeEnd ={0, 1, 0, 3, 12};
        int[] results = Java.moveZeros(extremeEnd);
        assertArrayEquals(new int[]{1,3,12,0,0},results);
    }

}

