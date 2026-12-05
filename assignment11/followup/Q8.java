import java.util.Scanner;
import java.util.TreeSet;
class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> s = new TreeSet<Integer>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter mark: ");
            int m = sc.nextInt();
            s.add(m);
        }

        System.out.println("Sorted marks: " + s);
        if (s.size() > 0) {
            System.out.println("Lowest mark: " + s.first());
            System.out.println("Highest mark: " + s.last());
        }
        System.out.println("Total unique marks: " + s.size());
    }
}
