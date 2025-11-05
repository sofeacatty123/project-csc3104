package LAB8;
//224704 
//NUR SOFEA BINTI MUHALIS 
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class q2 {
    private Queue queue;

    // Set up the queue before each test
    @BeforeEach
    void setUp() {
        queue = new Queue(); // Initialize a new queue
    }

    @Test
    void testIsEmptyInitially() {
        // Test that the queue is empty when initialized
        assertTrue(queue.isEmpty(), "Queue should be empty initially");
    }

    @Test
    void testIsFullInitially() {
        // Test that the queue is not full initially
        assertFalse(queue.isFull(), "Queue should not be full initially");
    }

    @Test
    void testEnQueueAndDeQueue() {
        queue.enQueue(10); // Enqueue an element
        assertEquals(10, queue.deQueue(), "Dequeued element should match the enqueued element");
    }

    @Test
    void testMultipleEnQueueAndDeQueue() {
        // Test enqueuing and dequeuing multiple elements
        queue.enQueue(1);
        queue.enQueue(2);
        queue.enQueue(3);
        assertEquals(1, queue.deQueue(), "First dequeued element should be 1");
        assertEquals(2, queue.deQueue(), "Second dequeued element should be 2");
        assertEquals(3, queue.deQueue(), "Third dequeued element should be 3");
    }

    @Test
    void testQueueFull() {
        // Test that the queue becomes full after enqueuing 5 elements
        queue.enQueue(1);
        queue.enQueue(2);
        queue.enQueue(3);
        queue.enQueue(4);
        queue.enQueue(5);
        assertTrue(queue.isFull(), "Queue should be full after enqueuing 5 elements");
    }

    @Test
    void testQueueOverFlow() {
        // Test overflow behavior by trying to enqueue more than the capacity
        queue.enQueue(1);
        queue.enQueue(2);
        queue.enQueue(3);
        queue.enQueue(4);
        queue.enQueue(5);
        queue.enQueue(6); // Attempt to enqueue when full
        assertEquals(1, queue.deQueue(), "First dequeued element should still be 1 after overflow attempt");
    }

    @Test
    void testDeQueueEmptyQueue() {
        // Test dequeueing from an empty queue
        assertEquals(-1, queue.deQueue(), "Dequeueing an empty queue should return -1");
    }

    @Test
    void testEnQueueAndDeQueueAfterReset() {
        // Test if the queue works correctly after being reset (emptying the queue)
        queue.enQueue(10);
        queue.deQueue();
        queue.enQueue(20);
        assertEquals(20, queue.deQueue(), "Dequeued element should match the enqueued element after reset");
    }

    // Test using assertEquals for other data types like String
    @Test
    void testEnQueueString() {
        String testString = "Test Element";
        queue.enQueue(testString.length()); // Enqueue the length of the string
        assertEquals(12, queue.deQueue(), "Dequeued element should be the length of the string");
    }

    // Test using assertEquals for double data type
    @Test
    void testEnQueueDouble() {
        double testDouble = 3.14;
        queue.enQueue((int) testDouble); // Enqueue the integer part of the double
        assertEquals(3, queue.deQueue(), "Dequeued element should be the integer part of the double");
    }

    // Test using assertTrue with two parameters for a custom failure message
    @Test
    void testQueueIsNotEmpty() {
        queue.enQueue(1);
        assertTrue(!queue.isEmpty(), "Queue should not be empty after enqueuing an element");
    }

    // Test using assertTrue with one parameter
    @Test
    void testQueueIsNotFullAfterEnqueueingLessThanCapacity() {
        queue.enQueue(1);
        queue.enQueue(2);
        assertTrue(queue.isFull() == false, "Queue should not be full after enqueuing only 2 elements");
    }
}
