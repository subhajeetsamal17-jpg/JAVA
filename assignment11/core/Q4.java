import java.util.PriorityQueue;
import java.util.Iterator;
class Q4 {
    public static void main(String[] args) {
        PriorityQueue<String> q = new PriorityQueue<String>();
        q.add("Mango");
        q.add("Apple");
        q.add("Orange");
        q.add("Banana");
        q.add("Grapes");

        System.out.println("Head element: " + q.peek());
        System.out.println("Queue elements:");
        Iterator<String> i = q.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }
}
