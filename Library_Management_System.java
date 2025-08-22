package projects;
import java.util.*;
class Node
{
	List<String> l;
	Node next;
	Node(List<String> l)
	{
		this.l=l;
		this.next=null;
	}
}
public class Library_Management_System {
	Node head=null;
	Scanner s=new Scanner(System.in);
	Map<List<String>,Integer> m=new HashMap<>();
	public void insert()
	{
		System.out.print("Enter the Book name: ");
		String b_name=s.next();
		System.out.print("Enter the Author name: ");
		String a_name=s.next();
		System.out.print("Enter the code: ");
		String code=s.next();
		List<String> l=new ArrayList<>() {{add(b_name);add(a_name);add(code);}};
		Node n=new Node(l);
		if(head==null)
		{
			head=n;
		}
		else
		{
			Node temp=head;
			while(temp.next!=null) 
			{
				temp=temp.next;
			}
			temp.next=n;
		}
		if(m.containsKey(l))
			m.put(l, m.get(l)+1);
		else
			m.put(l, 1);
	}
	public void removebook(Node l)
	{
		m.put(l.l, m.get(l.l)-1);
	}
	public void addbook(Node l)
	{
		m.put(l.l, m.get(l.l)+1);
	}
	public boolean issue_available(String st)
	{
		Node temp=head;
		while(temp!=null)
		{
			if(temp.l.contains(st))
			{
				removebook(temp);
				return true;
			}
				
			temp=temp.next;
		}
		return false;
	}
	public boolean return_available(String st)
	{
		Node temp=head;
		while(temp!=null)
		{
			if(temp.l.contains(st))
			{
				addbook(temp);
				return true;
			}
			temp=temp.next;
		}
		return false;
	}
	public boolean search(String st)
	{
		Node temp=head;
		while(temp!=null)
		{
			if(temp.l.contains(st))
			{
				return true;
			}
				
			temp=temp.next;
		}
		return false;
	}
	public void show()
	{
		for(Map.Entry<List<String>,Integer> e:m.entrySet())
		{
			System.out.println(e.getKey()+" "+e.getValue());
		}
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Library_Management_System lms=new Library_Management_System();
		
		int n=1;
		do
		{
			System.out.println("Welcome to Library Management System\n1.Add Book\n2.Issue Book\n3.Return Book\n4.Search for Book\n5.Display the Library");
			int choice=s.nextInt();
			switch(choice)
			{
			case 1:
			{
				lms.insert();
				System.out.println("Book Inserted Successfully!");
				break;
			}
			case 2:
			{
				System.out.print("Enter the book name to Issue: ");
				String st=s.next();
				if(lms.issue_available(st))
				{
					System.out.println("Book Issued Successfully");
				}
				else
				{
					System.out.println("Book Not Available");
				}
				break;
			}
			case 3:
			{
				System.out.print("Enter the book name to Return: ");
				String st=s.next();
				if(lms.return_available(st))
				{
					System.out.println("Book Returned Successfully");
				}
				else
				{
					System.out.println("Book is not available in the library record, Do you want to add it?");
					boolean ans=s.nextBoolean();
					if(ans)
					{
						lms.insert();	
						System.out.println("Book is Added Successfully");
					}
				}
				break;
			}
			case 4:
			{
				System.out.print("Enter the book name to Search: ");
				String st=s.next();
				if(lms.search(st))
				{
					System.out.println("Book "+st+" is available in the Library");
				}
				else
				{
					System.out.println("Book "+st+" is not available in the Library");
				}
				break;
			}
			case 5:
			{
				lms.show();
				break;
			}
			}
			System.out.print("Enter 1 to Continue: ");
			n=s.nextInt();
		}while(n==1);
	}
}
