package zoho;
import java.util.*;
public class Zoho_E_wallet {
	static Map<String,Transaction> tr=new HashMap<>();
	public static boolean isOk(long num)
	{
		if(Long.toString(num).length()<10 || Long.toString(num).length()>10)
			return false;
		return true;
	}
	public static boolean isEmail(String email)
	{
		String sym1="@";
		String sym2=".";
		int at=0,dot=0;
		int ch=0;
		for(int i=0;i<email.length();i++)
		{
			if(Character.isAlphabetic(email.charAt(i)))
				ch++;
			else if(sym1.equals(Character.toString(email.charAt(i))))
				at++;
			else if(sym2.equals(Character.toString(email.charAt(i))))
			{
				dot++;
				if(email.substring(i+1,email.length()).length()>5)
					return false;
			}
		}
		if(ch==0 || at==0 || dot==0)
			return false;
		return true;
	}
	public static boolean isUser(String u_name,Map<String,user> h)
	{
		if(h.containsKey(u_name))
			return true;
		return false;
	}
	public static boolean isUserLogin(Map<String,user> h,String u_name,String pass)
	{
		if(h.containsKey(u_name))
		{
			if(h.get(u_name).get_Password().equals(pass))
				return true;
		}
		return false;
	}
	public static void showmenu(Map<String,user> h, String u_name)
	{
		Scanner s=new Scanner(System.in);
		Random r=new Random();
		List<Transaction> trans=new ArrayList<>();
		System.out.println("1.ADD OR UPDATE BANK\n2.PURCHASE\n3.TRANSACTION HISTORY AND FILTERS\n4.BILL GENERATION AND SETTLEMENTS\n5.REWARDS AND REDEEM\n6.PENALTIES FOR LATE PAYMENTS\n7.FREEZE ACCOUNTS\n8.LOGOUT");
		int choice=s.nextInt();
		switch(choice)
		{
			case 1:
			{
				if(h.get(u_name).get_Bank_Name().equals("Sample"))
				{
					System.out.println("Your Bank Account is not Added.. To Proceed (Enter 1)");
					int v=s.nextInt();
					if(v==1)
					{
						System.out.print("Enter Your Bank Name: ");
						String b_name=s.nextLine();
						s.nextLine();
						System.out.print("Enter Your Branch: ");
						String br_name=s.next();
						System.out.print("Enter Your AC Number: ");
						long ac=s.nextLong();
						System.out.print("Enter Your IFSC Code: ");
						String ifsc=s.next();
						System.out.print("Enter Your Account Balance: ");
						int acc_balance=s.nextInt();
						if(h.containsKey(u_name))
						{
							h.get(u_name).set_Bank_Name(b_name);
							h.get(u_name).set_Branch_Name(br_name);
							h.get(u_name).set_AC(ac);
							h.get(u_name).set_IFSC(ifsc);
							h.get(u_name).set_Acc_Balance(acc_balance);
						}
						System.out.println("Account Details Added Successfully");
					}
				}
				else
				{
					System.out.println("You have Added Your Bank Account Already.. Please Find out the below category to Update");
					System.out.print("(1.Bank Name 2.Branch Name 3.AC Number 4.IFSC 5.Account Balance)");
					int g=s.nextInt();
					if(g==1)
					{
						System.out.print("Enter the New Bank Name: ");
						String n_bank=s.nextLine();
						s.nextLine();
						h.get(u_name).set_Bank_Name(n_bank);
					}
					else if(g==2)
					{
						System.out.print("Enter the New Branch Name: ");
						String n_branch=s.next();
						h.get(u_name).set_Branch_Name(n_branch);
					}
					else if(g==3)
					{
						System.out.print("Enter the New AC: ");
						long ac=s.nextLong();
						h.get(u_name).set_AC(ac);
					}
					else if(g==4)
					{
						System.out.print("Enter the New IFSC Code: ");
						String n_ifsc=s.next();
						h.get(u_name).set_IFSC(n_ifsc);
					}
					else if(g==5)
					{
						System.out.print("Enter the New Account Balance: ");
						int acc_balance=s.nextInt();
						h.get(u_name).set_Acc_Balance(acc_balance);
						
					}
					System.out.println("Details Updated Successfully");
				}
				break;
			}
			case 2:
			{
				System.out.print("Enter the Purchase Date(DD/MM/YYYY): ");
				String date=s.next();
				System.out.print("Enter the purchase Amount: " );
				int amnt=s.nextInt();
				System.out.print("Enter the Category:(Dining,Books,Travel,Subscription,Entertainment) ");
				String category=s.next();
				System.out.print("Please Enter the Mode of Payment(1.Bank Account 2.E-Wallet): ");
				int t=s.nextInt();
				String transaction="Debit Successfull";
				if(t==1)
				{
						int rt=r.nextInt(100000);
						System.out.println("To Confirm Your Transaction Please Enter the OTP: "+rt);
						int ans=s.nextInt();
						if(rt==ans)
						{
							System.out.println("OTP Verified Successfully");
							if(h.get(u_name).get_Acc_Balance()>=amnt)
							{
								h.get(u_name).set_Acc_Balance(h.get(u_name).get_Acc_Balance()-amnt);
								System.out.println("Payment Transactioned Successfully");
							}
							else
							{
								System.out.println("Insufficient Balance");
								transaction="Debit Failure";
							}
						}
						else
						{
							System.out.println("OTP Verified Unsuccessfull");
							transaction="Debit Failure";
						}
						h.get(u_name).addTransaction(u_name, date, amnt, category, "Acc-Balance", transaction);
				}
				else if(t==2)
				{
					int rt=r.nextInt(100000);
					System.out.println("To Confirm Your Transaction Please Enter the OTP: "+rt);
					int ans=s.nextInt();
	
						if(rt==ans)
						{
							System.out.println("OTP Verified Successfully");
							if(amnt<=h.get(u_name).get_Wallet_Balance())
							{
								h.get(u_name).set_Wallet_Balance(h.get(u_name).get_Wallet_Balance()-amnt);
								System.out.println("Payment Transactioned Successfully");
							}
							else
							{
								System.out.println("Insufficient Balance");
								transaction="Debit Failure";
							}
							
						}
						else
						{
							System.out.println("OTP Verified Unsuccessfull");
							transaction="Debit Failure";
						}
						h.get(u_name).addTransaction(u_name, date, amnt, category, "e-wallet", transaction);
				}
				break;
			}
			case 3:
			{
				System.out.println("OVERALL TRANSACTION HISTORY FOR "+u_name);
				if(h.containsKey(u_name))
					System.out.println(h.get(u_name).getTransaction());
				break;
			}
			case 4:
			{
				break;
			}
			case 5:
			{
				break;
			}
			case 6:
			{
				break;
			}
			case 7:
			{
				break;
			}
			case 8:
			{
				break;
			}
			case 9:
			{
				break;
			}
			default:
			{
				break;
			}
		}
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Map<String,user> h=new HashMap<>();
		int n=1,wallet=1;
		while(n!=3)
		{
			System.out.println("WELCOME TO ZOHO E WALLET..\n1.Signup\n2.Signin\n3.Exit");
			int ch=s.nextInt();
			switch(ch)
			{
				case 1:
				{
					System.out.print("Enter Your Full Name: ");
					String name=s.nextLine();
					s.nextLine();
					System.out.print("Enter Your Mobile Number: ");
					long mob=s.nextLong();
					if(!isOk(mob))
					{
						System.out.println("Mobile Number is Not Correct");
						break;
					}
					System.out.print("Enter Your Email: ");
					String email=s.next();
					if(!isEmail(email))
					{
						System.out.println("Email is Not Correct");
						break;
					}
					System.out.print("Enter the User name: ");
					String un=s.next();
					if(isUser(un,h))
					{
						System.out.println("Username already exists!");
						break;
					}					
					System.out.println("Enter the Password: ");
					String pass=s.next();
					h.put(un,new user(wallet++,name,mob,email,un,pass));
					System.out.println("User Added SuccessFully");
					break;
				}
				case 2:
				{
					System.out.print("Enter the User name: ");
					String u_name=s.next();
					System.out.print("Enter the Password: ");
					String pass=s.next();
					if(isUserLogin(h,u_name,pass))
					{
						System.out.println(u_name+" Signed in Successfully");
						int gv=1;
						while(gv==1)
						{
							showmenu(h,u_name);
							System.out.println("Do you want to Continue: (1/0)");
							gv=s.nextInt();
						}
					}
					else
					{
						System.out.println("Login Credentials were Wrong");
					}
					break;
				}
				case 3:
				{
					n=3;
					break;
				}
				default:
					System.out.println("Invalid Choice!");
					break;
			}
		}
		s.close();
	}
}
