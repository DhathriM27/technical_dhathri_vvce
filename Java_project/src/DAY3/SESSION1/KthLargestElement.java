package DAY3.SESSION1;

import java.util.PriorityQueue;

public class KthLargestElement {
  public static void main(String[] args) {

        //KthLargestElement obj = new KthLargestElement();

        int[] nums = {3, 2, 1, 6, 6, 4};

        int k = 3;
 
//delet at front and insertion at rear --->pq
        // Min Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>();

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

        System.out.println("Kth Largest Element = " + pq.peek());
    }
}