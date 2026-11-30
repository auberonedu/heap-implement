import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A min-heap. 
 * 
 * Must contain functionality for the following: (n = # of elements in heap)
 * 
 * Adding a new value to the heap  O(log(n))
 * Popping the front of the heap O(log(n))
 * Peeking at the front of the heap without removing the element O(1)
 * Getting the size of the heap O(1)
 * Checking whether the heap is empty O(1)
 * 
 * 
 * The Heap must hold ints
 * 
 * Use List/ArrayList as a backing array, but DO NOT use the 
 * PriorityQueue class. Do not make Node objects, use array
 * indexing instead.
 * 
 * It is up to you to make design decisions about how to:
 *  - name methods
 *  - determine return value and argument types
 *  - hold private instance variables
 */
public class Heap {

    // initialize size, arraylist
    private int size;
    private ArrayList<Integer> items;

    // constructors
    public Heap() {
        this.items = new ArrayList<Integer>();
        this.size = 0;
    }

    public Heap(ArrayList<Integer> items) {
        this.items = new ArrayList<Integer>();

        this.items.addAll(items);
        Collections.sort(this.items);

        this.size = this.items.size();
    }

    // methods

    public int get(int index) {
        return items.get(index);
    }

    public void add(int val) {
        size++;
        items.add(val);

        int valIndex = size - 1;
        int newIndex = (size - 1) / 2;

        while (items.get(newIndex) > val) {

            Collections.swap(items, valIndex, newIndex);

            valIndex = newIndex;
            newIndex = (valIndex - 1) / 2;
            
        }
    }

    public int pop() {
        if (size == 0) {
            throw new NullPointerException();
        }

        // save popped val, move last item to top of heap
        int popped = items.get(0);

        // grab + remove last item
        int last = items.removeLast();

        size--;

        if (size == 0) return popped;
        
        items.set(0, last);

        int index = 0;

        while ((2 * index + 1 < items.size() && last > items.get(2 * index + 1)) || 
               (2 * index + 2 < items.size() && last > items.get(2 * index + 2))) {
            
                if (2 * index + 2 >= items.size()) {

                    // Swap values
                    Collections.swap(items, index, 2 * index + 1);

                    // Update index
                    index = 2 * index + 1;
                    
                } else {

                    if (items.get(2 * index + 1) < items.get(2 * index + 2)) {
                        // Swap values
                        Collections.swap(items, index, 2 * index + 1);

                        // Update index
                        index = 2 * index + 1;
                    } else {
                        // Swap values
                        Collections.swap(items, index, 2 * index + 2);

                        // Update index
                        index = 2 * index + 2;
                    }
                }
            }

        return popped;
    }

    public int peek() {
        if (size == 0) throw new NullPointerException();

        return items.get(0);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        if (size == 0) return true;

        return false;
    }


}