import dataStructures.MyArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

class MyArrayListTest {
    MyArrayList list;
    @BeforeEach
    void setUp(){
        list = new MyArrayList();
    }
@Test
void testThatArrayListIsEmpty(){
    assertTrue(list.isEmpty());
    }

 @Test
 void testThatArrayListCanBeAdded(){
     list.add(1);
     list.add(2);
     list.add(3);
     list.add(4);
     assertEquals(4,list.getSize());
 }
 @Test
 void testThatArrayListContainsValue(){
     list.add(1);
     list.add(2);
   assertTrue(list.contains(1));
    }
    @Test
    void testThatArrayListCanBeRemoved(){
        list.add(1);
        list.add(2);
        list.add(3);
        assertTrue(list.remove(2));
    }
}