
import dataStructures.MyOwnStack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyOwnStackTest {

    MyOwnStack myOwnStack;

    @BeforeEach
     void setUp() {
        myOwnStack = new MyOwnStack();
         }


    @Test
    void testIfStackIsEmpty() {
     assertTrue(myOwnStack.isEmpty());
    }
    @Test
    void testWithout_RemovingStack(){
          myOwnStack.array[myOwnStack.array.length-1 ]=0;

         assertEquals("Not filled", myOwnStack.peek());
    }

    @Test
    void testThatObjectIsPushedToTheTop(){
         assertNotNull(myOwnStack);
        assertEquals(5,myOwnStack.push(5));


     }
     @Test
    void testThatItemIsFound(){
         myOwnStack.push(12);
         myOwnStack.push(13);
         myOwnStack.push(11);

         assertEquals(12,myOwnStack.search(12));
     }

}
