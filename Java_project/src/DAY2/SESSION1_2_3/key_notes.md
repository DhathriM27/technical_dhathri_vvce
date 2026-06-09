## queue
-offer
-poll
## ll
-add
-remove
## creating own datatype
student--->name
       --->marks
instead of List<Integer>
                  |
                  |
                  *
                  Warpper class-->change the name to student
 ## set interface in java   
  1. hash set
    -the values are not in sorted order
    -no dupes
    -only one null is allowed
  2. linkedhashedset
 -
 insertion order is maintained
 -not sorted
 -no dupes
 -one null
  3. tree set
 -it maintains sorted
 -no dupes
 -no null values
 -treeset
 ## time complexity for set operations
  1. Hashed Set,LikedHashedSet ->O(1)
  2. TreeSet ->O(logn) --->uses red black tree
## list interface
-stores ordered elements
-can store dupes
-indexed elements


## Classes implemented the LIst interface
  1. ArrayList
  -dynamic array
  -Ordered is maintained
  Linked list-->Double linked lis
  2. Vector
  -Dynamic Array
  -Alternative for arraylist
 3. Stack
 -LIFO


## MAP INTERFACE
-Key and Value Pairs
Classes implement and the Map interface:
1. HashMap
  - no order
  - not sorted
  - can have null
2. LinkedHashMap
  - order is maintained
  - not sorted
  - can have null
3. TreeMap
  - Sorted order
  - cannot have NULL
4. HashTable


## Queue Interface
*Operates on FIFO
Classes implement and the Queue interface:
  1. LinkedList
    - Simple Queue
  2. PriorityQueue(Min heap):
    - Priority based interface
  3. ArrayDequeue:
    - Doubly ended queue-->FASTEST
  4. Deque(DEQ):Doubly ended queue
