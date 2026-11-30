import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class HeapTest {

    @Test 
    public void testAddIntegerLast() {
        ArrayList<Integer> list = new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6));
        Heap testHeap = new Heap(list);

        Heap testHeap2 = new Heap(new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6, 7)));

        testHeap.add(7);

        assertEquals(testHeap.get(7), testHeap2.get(7));
    }

    @Test 
    public void testAddIntegerFirst() {
        ArrayList<Integer> list = new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6));
        Heap testHeap = new Heap(list);

        Heap testHeap2 = new Heap(new ArrayList<>(List.of(-1, 0, 1, 2, 3, 4, 5, 6)));

        testHeap.add(-1);

        assertEquals(testHeap.get(0), testHeap2.get(0));
    }

    @Test 
    public void testAddIntegerMiddle() {
        ArrayList<Integer> list = new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6));
        Heap testHeap = new Heap(list);

        Heap testHeap2 = new Heap(new ArrayList<>(List.of(0, 1, 2, 2, 4, 5, 6, 3)));

        testHeap.add(2);

        assertEquals(testHeap.get(3), testHeap2.get(3));
        assertEquals(testHeap.get(7), testHeap2.get(7));
    }

    @Test
    public void testPop() {
        Heap testHeap = new Heap(new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6, 7)));
        int val = testHeap.pop();

        assertEquals(0, val);
        assertEquals(7, testHeap.size());
    }

    @Test
    public void testPopSingle() {
        Heap testHeap = new Heap(new ArrayList<>(List.of(0)));
        int val = testHeap.pop();

        assertEquals(0, val);
        assertEquals(0, testHeap.size());
    }

    @Test
    public void testPopEmpty() {
        Heap testHeap = new Heap();

        assertThrows(NullPointerException.class, () -> testHeap.pop());
    }

    @Test
    public void testPeek() {
        Heap testHeap = new Heap(new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6, 7)));

        assertEquals(0, testHeap.peek());
    }

    @Test
    public void testPeekSingle() {
        Heap testHeap = new Heap(new ArrayList<>(List.of(1)));

        assertEquals(1, testHeap.peek());
    }

    @Test
    public void testPeekEmpty() {
        Heap testHeap = new Heap();

        assertThrows(NullPointerException.class, () -> testHeap.peek());
    }

    @Test 
    public void testSize() {
        Heap testHeap = new Heap(new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6, 7)));

        assertEquals(8, testHeap.size());
    }

    @Test 
    public void testSizeEmpty() {
        Heap testHeap = new Heap();

        assertEquals(0, testHeap.size());
    }

    @Test 
    public void testIsEmptyFull() {
        Heap testHeap = new Heap(new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6, 7)));

        assertEquals(false, testHeap.isEmpty());
    }

        @Test 
    public void testIsEmpty() {
        Heap testHeap = new Heap();

        assertEquals(true, testHeap.isEmpty());
    }
}
