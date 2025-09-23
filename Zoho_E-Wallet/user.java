package zoho;
import java.util.*;
class user
{
	private String f_name;
	private long mob;
	private String email;
	private String u_name;
	private String pass;
	private int walletId;
	private String bank_name="Sample";
	private String branch_name;
	private long ac;
	private String ifsc;
	private int Walletbalance;
	private int acc_balance;
	private List<Transaction> t;
	user(int walletId,String f_name,long mob,String email,String u_name, String pass)
	{
		this.walletId=walletId;
		this.f_name=f_name;
		this.mob=mob;
		this.email=email;
		this.pass=pass;
		this.u_name=u_name;
		this.Walletbalance=5000;
	}
	public void addTransaction(String name,String date,int amnt,String category,String type,String transaction)
	{
		t.add(new Transaction(name,date,amnt,category,type,transaction));
	}
	public List<Transaction> getTransaction()
	{
		return t;
	}
	public int get_Wallet_Balance()
	{
		return Walletbalance;
	}
	public void set_Wallet_Balance(int amnt)
	{
		Walletbalance=amnt;
	}
	public int get_Acc_Balance()
	{
		return acc_balance;
	}
	public void set_Acc_Balance(int acc)
	{
		this.acc_balance=acc;
	}
	public void set_Bank_Name(String bank_name)
	{
		this.bank_name=bank_name;
	}
	public void set_Branch_Name(String branch_name)
	{
		this.branch_name=branch_name;
	}
	public void set_IFSC(String IFSC)
	{
		ifsc=IFSC;
	}
	public void set_AC(long ac)
	{
		this.ac=ac;
	}
	public String get_Bank_Name()
	{
		return bank_name;
	}
	public String get_Branch_Name()
	{
		return branch_name;
	}
	public String get_IFSC()
	{
		return ifsc;
	}
	public long get_AC()
	{
		return ac;
	}
	public int get_Wallet_Id()
	{
		return walletId;
	}
	public String getName()
	{
		return f_name;
	}
	public long getMob()
	{
		return mob;
	}
	public String getEmail()
	{
		return email;
	}
	public String get_User_Name()
	{
		return u_name;
	}
	public String get_Password()
	{
		return pass;
	}
}
class Transaction
{
	private String u_name;
	private String date;
	private int amnt;
	private String category;
	private String debit;
	private String type;
	Transaction(String u_name,String date,int amnt,String category,String type,String debit)
	{
		this.u_name=u_name;
		this.date=date;
		this.amnt=amnt;
		this.category=category;
		this.type=type;
		this.debit=debit;
	}
	public String getType()
	{
		return type;
	}
	public void setType(String type)
	{
		this.type=type;
	}
	public String getU_name() {
		return u_name;
	}
	public void setU_name(String u_name) {
		this.u_name = u_name;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public int getAmnt() {
		return amnt;
	}
	public void setAmnt(int amnt) {
		this.amnt = amnt;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getDebit() {
		return debit;
	}
	public void setDebit(String debit) {
		this.debit = debit;
	}
}