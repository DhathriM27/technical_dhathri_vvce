package DAY3.SESSION1;
import java.util.Collections;
import java.util.PriorityQueue;

public class KthSmallestElement {
    public static void main(String[] args) {

     //   KthSmallestElement obj = new KthSmallestElement();

        int[] nums = {3, 2, 1, 6, 6, 4};

        int k = 3;
 
//dele at front and insertion at rear --->pq
        // Min Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {

            pq.offer(num);

            // Keep only k elements
            if (pq.size() > k) {
                pq.poll();
            }
       

        // kth largest element
       // return pq.peek();
    }

  

       // int ans = obj.findKthLargest(nums, k);

        System.out.println("Kth Smallest Element = " + pq.peek());
    }
}
