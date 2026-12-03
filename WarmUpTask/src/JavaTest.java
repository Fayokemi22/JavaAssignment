import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JavaTest {
    Java java;
    @BeforeEach
public void setup() {
        java = new Java();
    }
    @Test
void testForTheSecondLargestNumber(){
    int [] numbers = {4, 9, 2, 9, 7};
    assertEquals("Second Largest is" + 7,"Second Largest is"+ Java.number(numbers));
    }
@Test
void testForThe2ndLargestNumber(){
    int[] secondNumber = {5, 5, 5};
    assertEquals("The Second Largest is: " + 0,"The Second Largest is: " + Java.number(secondNumber));
}

@Test
    void testForTheSecondsLargestNumber(){
    int[] thirdNumber = {1,2};
    assertEquals("Second Largest is: " + 1,"Second Largest is: " + Java.number(thirdNumber));

}

@Test
    void testThatDuplicateNumberCanBeRemovedAndCount(){
    int [] doubleNumber = {1, 1, 2, 3, 3, 3, 4};
    assertEquals("duplicate removed : " + 4, "duplicate removed : " + Java.removeDuplicates(doubleNumber) );

}
}

