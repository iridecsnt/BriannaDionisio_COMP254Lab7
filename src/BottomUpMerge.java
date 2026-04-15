import java.util.LinkedList;
import java.util.Queue;

public class BottomUpMerge {

    public static Queue<Integer> mergeSort(int[] items) {
        Queue<Queue<Integer>> masterQueue = new LinkedList<>();

        // Put every item into its own little queue
        for (int item : items) {
            Queue<Integer> singleQueue = new LinkedList<>();
            singleQueue.add(item);
            masterQueue.add(singleQueue);
        }

        // Grab two queues, merge them, put them back. Repeat until only 1 queue is left.
        while (masterQueue.size() > 1) {
            Queue<Integer> q1 = masterQueue.poll();
            Queue<Integer> q2 = masterQueue.poll();
            
            Queue<Integer> merged = merge(q1, q2);
            masterQueue.add(merged); // toss it back to the end of the line
        }

        // The last one standing is our fully sorted queue
        return masterQueue.poll();
    }

    private static Queue<Integer> merge(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> result = new LinkedList<>();

        // Compare the front of both queues and pull the smaller number
        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                result.add(q1.poll());
            } else {
                result.add(q2.poll());
            }
        }

        // If q1 still has leftovers, dump them in
        while (!q1.isEmpty()) {
            result.add(q1.poll());
        }

        // If q2 still has leftovers, dump them in
        while (!q2.isEmpty()) {
            result.add(q2.poll());
        }

        return result;
    }

    // Testing the logic
    public static void main(String[] args) {
        int[] testArray = {38, 27, 43, 3, 9, 82, 10};
        
        System.out.print("Original array: ");
        for (int num : testArray) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Run the sort
        Queue<Integer> sorted = mergeSort(testArray);

        System.out.print("Sorted queue: ");
        while (!sorted.isEmpty()) {
            System.out.print(sorted.poll() + " ");
        }
        System.out.println();
    }
}