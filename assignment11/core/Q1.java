import java.util.LinkedList;
class Q1 {
    public static void main(String[] args) {
        LinkedList<Integer> a = new LinkedList<Integer>();
        LinkedList<Integer> b = new LinkedList<Integer>();
        LinkedList<Integer> c = new LinkedList<Integer>();

        a.add(10);
        a.add(20);
        a.add(30);
        b.add(40);
        b.add(50);
        b.add(60);

        c.addAll(a);
        c.addAll(b);

        System.out.println("First list: " + a);
        System.out.println("Second list: " + b);
        System.out.println("Merged list: " + c);
    }
}
