import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int bookId;
    String title, authorName;
    double price;

    Book(int id, String t, String a, double p) {
        bookId = id;
        title = t;
        authorName = a;
        price = p;
    }

    void display() {
        System.out.println(bookId + "  " + title + "  " + authorName + "  " + price);
    }
}

class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> a = new ArrayList<Book>();
        int ch;

        do {
            System.out.println("\n1.Add  2.Remove  3.Search  4.Display  5.Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter book id: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter title: ");
                String t = sc.nextLine();
                System.out.print("Enter author name: ");
                String au = sc.nextLine();
                System.out.print("Enter price: ");
                double p = sc.nextDouble();

                a.add(new Book(id, t, au, p));
                System.out.println("Book added successfully");
            } else if (ch == 2) {
                System.out.print("Enter book id to remove: ");
                int id = sc.nextInt();
                boolean f = false;

                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).bookId == id) {
                        a.remove(i);
                        f = true;
                        break;
                    }
                }

                if (f)
                    System.out.println("Book removed successfully");
                else
                    System.out.println("Book not found");
            } else if (ch == 3) {
                System.out.print("Enter book id to search: ");
                int id = sc.nextInt();
                boolean f = false;

                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).bookId == id) {
                        System.out.println("Book found:");
                        a.get(i).display();
                        f = true;
                        break;
                    }
                }

                if (!f)
                    System.out.println("Book not found");
            } else if (ch == 4) {
                if (a.size() == 0)
                    System.out.println("No books available");
                else {
                    for (int i = 0; i < a.size(); i++) {
                        a.get(i).display();
                    }
                }
            }
        } while (ch != 5);
    }
}
