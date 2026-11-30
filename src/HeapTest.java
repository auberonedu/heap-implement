import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class HeapTest {

    private Heap testHeap;

    @BeforeEach
    void setUp() {
        ArrayList<Integer> list = new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6));
        testHeap = new Heap(list);
    }


    @Test 
    void testAddInteger() {
        testHeap.add(7);

        
    }
}
