import java.util.ArrayList;
import java.util.Iterator;
class Q6 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        a.add(111);
        a.add(222);
        a.add(333);
        a.add(444);
        a.add(555);

        System.out.println("Original list:");
        Iterator<Integer> i = a.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }

        a.remove(0);
        a.remove(a.size() - 1);
        System.out.println("Final list: " + a);
    }
}
