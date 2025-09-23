package trees;
import java.util.*;

class Node {
    List<String> l;
    Node next;
    Node(List<String> l) {
        this.l = l;
        this.next = null;
    }
}

class StudentRecord {
    String studentName;
    List<String> book;
    Date issueDate;
    Date dueDate;

    StudentRecord(String studentName, List<String> book, Date issueDate, Date dueDate) {
        this.studentName = studentName;
        this.book = book;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "Student: " + studentName +
               ", Book: " + book +
               ", Issue Date: " + issueDate +
               ", Due Date: " + dueDate;
    }
}

public class Library_Management_System {
    Node head = null;
    Scanner s = new Scanner(System.in);
    Map<List<String>, Integer> m = new HashMap<>();
    List<StudentRecord> issuedBooks = new ArrayList<>();

    public void insert() {
        System.out.print("Enter the Book name: ");
        String b_name = s.next();
        System.out.print("Enter the Author name: ");
        String a_name = s.next();
        System.out.print("Enter the code: ");
        String code = s.next();
        List<String> l = new ArrayList<>() {{
            add(b_name);
            add(a_name);
            add(code);
        }};
        Node n = new Node(l);
        if (head == null) {
            head = n;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = n;
        }
        if (m.containsKey(l))
            m.put(l, m.get(l) + 1);
        else
            m.put(l, 1);
    }

    public void removebook(Node l) {
        m.put(l.l, m.get(l.l) - 1);
    }

    public void addbook(Node l) {
        m.put(l.l, m.get(l.l) + 1);
    }

    public boolean issue_available(String st) {
        Node temp = head;
        while (temp != null) {
            if (temp.l.contains(st) && m.get(temp.l) > 0) {
                removebook(temp);
                System.out.print("Enter Student Name: ");
                String studentName = s.next();

                Date issueDate = new Date();
                Calendar c = Calendar.getInstance();
                c.setTime(issueDate);
                c.add(Calendar.DAY_OF_MONTH, 14); 
                Date dueDate = c.getTime();

                issuedBooks.add(new StudentRecord(studentName, temp.l, issueDate, dueDate));
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public boolean return_available(String st) {
        Node temp = head;
        while (temp != null) {
            if (temp.l.contains(st)) {
                addbook(temp);

                Iterator<StudentRecord> it = issuedBooks.iterator();
                while (it.hasNext()) {
                    StudentRecord record = it.next();
                    if (record.book.equals(temp.l)) {
                        it.remove();
                        System.out.println("Returned by " + record.studentName +
                                           " (Due Date was: " + record.dueDate + ")");
                        break;
                    }
                }
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public boolean search(String st) {
        Node temp = head;
        while (temp != null) {
            if (temp.l.contains(st)) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public void show() {
        for (Map.Entry<List<String>, Integer> e : m.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }

    public void showIssuedBooks() {
        if (issuedBooks.isEmpty()) {
            System.out.println("No books are currently issued.");
        } else {
            for (StudentRecord record : issuedBooks) {
                System.out.println(record);
            }
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Library_Management_System lms = new Library_Management_System();

        int n = 1;
        do {
            System.out.println("\nWelcome to Library Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search for Book");
            System.out.println("5. Display the Library");
            System.out.println("6. Show Issued Books");

            int choice = s.nextInt();
            switch (choice) {
                case 1: {
                    lms.insert();
                    System.out.println("Book Inserted Successfully!");
                    break;
                }
                case 2: {
                    System.out.print("Enter the book name to Issue: ");
                    String st = s.next();
                    if (lms.issue_available(st)) {
                        System.out.println("Book Issued Successfully");
                    } else {
                        System.out.println("Book Not Available");
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter the book name to Return: ");
                    String st = s.next();
                    if (lms.return_available(st)) {
                        System.out.println("Book Returned Successfully");
                    } else {
                        System.out.println("Book is not available in the library record, Do you want to add it?");
                        boolean ans = s.nextBoolean();
                        if (ans) {
                            lms.insert();
                            System.out.println("Book is Added Successfully");
                        }
                    }
                    break;
                }
                case 4: {
                    System.out.print("Enter the book name to Search: ");
                    String st = s.next();
                    if (lms.search(st)) {
                        System.out.println("Book " + st + " is available in the Library");
                    } else {
                        System.out.println("Book " + st + " is not available in the Library");
                    }
                    break;
                }
                case 5: {
                    lms.show();
                    break;
                }
                case 6: {
                    lms.showIssuedBooks();
                    break;
                }
            }
            System.out.print("Enter 1 to Continue: ");
            n = s.nextInt();
        } while (n == 1);
    }
}
