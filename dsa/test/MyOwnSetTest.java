import dataStructures.MyOwnSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyOwnSetTest {
    MyOwnSet myOwnSet;

    @BeforeEach
    void setUp() {
        myOwnSet = new MyOwnSet();
    }

    @Test
    void testThatIsEmpty() {
        assertTrue(myOwnSet.isEmpty());
    }

    @Test
    void testAdd() {
        myOwnSet.add(1);
        assertTrue(myOwnSet.isEmpty());
    }


}
