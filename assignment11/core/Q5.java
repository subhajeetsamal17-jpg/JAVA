import java.util.ArrayList;
import java.util.Iterator;
class Q5 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        a.add(100);
        a.add(200);
        a.add(300);
        a.add(400);
        a.add(500);

        System.out.println("ArrayList:");
        Iterator<Integer> i = a.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }

        a.add(600);
        System.out.println("After adding 600: " + a);
        System.out.println("Value at index 3: " + a.get(3));
        a.set(2, 250);
        System.out.println("After updating index 2: " + a);
        System.out.println("Is 200 present? " + a.contains(200));
    }
}
