// Single inheritance
// Organized from the uploaded Java practice notes.

class Account
{
	void bankaccount()
	{
		System.out.println("acc");
	}
}
class Savings extends Account
{
	void savingsaccount()
	{
		System.out.println("savingacc");
	}
} 
class Current extends Savings
{
	void currentaccount()
	{
		System.out.println("currentacc");
	}
} 
	public class 09-SingleInheritance{
		public static void main(String[] args){
			Current obj = new Current();
			obj.bankaccount();
			obj.savingsaccount();
			obj.currentaccount();
		}
	
	}
