import java.util.LinkedList;
import java.util.Iterator;
class Q2 {
    public static void main(String[] args) {
        LinkedList<String> a = new LinkedList<String>();
        a.add("Alex");
        a.add("Rony");
        a.add("John");
        a.add("Smith");

        Iterator<String> i = a.descendingIterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }
}
