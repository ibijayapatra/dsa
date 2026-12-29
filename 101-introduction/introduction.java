// | Structure | Access | Insert | Delete | Use Case |
// |---|---|---|---|---|
// | Array / `ArrayList` | O(1) | O(1)* | O(n) | Fast index access |
// | `LinkedList` | O(n) | O(1)** | O(1)** | Frequent insert/delete |
// | `HashMap` / `HashSet` | O(1) avg | O(1) avg | O(1) avg | Key lookup, uniqueness |
// | Stack (`ArrayDeque`) | — | O(1) | O(1) | LIFO (undo, DFS) |
// | Queue (`LinkedList`) | — | O(1) | O(1) | FIFO (BFS, scheduling) |
// | `PriorityQueue` | — | O(log n) | O(log n) | Always get min/max |
// | `TreeMap` / `TreeSet` | O(log n) | O(log n) | O(log n) | Sorted keys/elements |



import java.util.*;

public class DSA {
    public static void main(String[] args) {
        // Static array
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println(Arrays.toString(arr));

        // Dynamic list
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);  // [10, 20, 30]
    }
}   



