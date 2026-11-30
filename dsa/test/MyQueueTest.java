import dataStructures.MyQueue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class MyQueueTest {
   private MyQueue myQueue;
   @BeforeEach
   public void setUp() {

       myQueue = new MyQueue();
   }

    @Test
    public void testThatTheQueueIsEmpty(){

        assertTrue(myQueue.isEmpty());
    }
@Test
    public void testThatTheQueueIsNotEmpty(){
       myQueue.isAdd(12);
       myQueue.isAdd(23);
       myQueue.isAdd(34);


       assertEquals(3, myQueue.getSize());

 }
 @Test
    public void testThatTheQueuCanBeRemoved(){
     myQueue.isAdd(12);
     myQueue.isAdd(23);

     myQueue.isRemove(23);
        assertEquals(1,myQueue.getSize());
    }
    @Test
    public void testThatPeekShouldCheck(){
       myQueue.isAdd(12);
       myQueue.isAdd(23);
        assertEquals(12,myQueue.peek());
    }


}