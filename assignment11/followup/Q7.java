import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;
class Q7 {
    public static void main(String[] args) {
        LinkedList<String> a = new LinkedList<String>();
        a.add("Alex");
        a.add("Sipser");
        a.add("Charlie");
        a.add("Smith");
        a.add("Jones");
        a.add("Andrew");

        System.out.println("Forward:");
        Iterator<String> i = a.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }

        System.out.println("Backward:");
        Iterator<String> j = a.descendingIterator();
        while (j.hasNext()) {
            System.out.println(j.next());
        }

        a.addFirst("Rony");
        System.out.println("After adding Rony: " + a);

        a.addLast("John");
        System.out.println("After adding John: " + a);

        a.remove("Sipser");
        System.out.println("After removing Sipser: " + a);
    }
}
