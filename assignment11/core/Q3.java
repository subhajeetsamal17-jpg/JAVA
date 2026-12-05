import java.util.Stack;
import java.util.Iterator;
class Q3 {
    public static void main(String[] args) {
        Stack<String> s = new Stack<String>();
        s.push("Apple");
        s.push("Banana");
        s.push("Mango");
        s.push("Orange");
        s.push("Grapes");

        System.out.println("Stack elements:");
        Iterator<String> i = s.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }

        s.pop();
        s.pop();

        System.out.println("After two deletions: " + s);
    }
}
