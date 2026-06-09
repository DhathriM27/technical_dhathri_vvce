package DAY2.SESSION1_2_3;
import java.util.*;

public class ReverseFirstKValueOfQueue {
    //            return type        takes the entire val of q ,k
    public static Queue<Integer> reverseK (Queue<Integer> queue,int k){
        //create a stack 
        Stack<Integer> stack = new Stack<>();
        // first k to stack
        for(int i=0;i<k;i++){
            stack.push(queue.poll());//from stack to queue
        }
//pop stack and add to queue
while(!stack.isEmpty()){
    queue.offer(stack.pop());
}
int n=queue.size();
for(int i=0;i<n-k;i++){
    queue.offer(queue.poll());
}
        return queue;
    }
    public static void main(String args[]){
        List<Integer> aList = new ArrayList<>();
System.out.println("enter the no of elements");
Scanner sc =new Scanner(System.in);
int n=sc.nextInt();
System.out.println("enter the elements");
for(int i=0;i<n;i++){
    aList.add(sc.nextInt());
}
// convert that into Queue
Queue<Integer> queue= new LinkedList<>();
// adding to queue from arraylist
for(int value:aList){
    queue.offer(value);
}
System.out.println("original queue");
System.out.println(queue);
System.out.println("enter the k value");
int k=sc.nextInt();
System.out.println(reverseK(queue,k));

    }
}
