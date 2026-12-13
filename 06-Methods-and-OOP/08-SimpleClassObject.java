// Simple class and object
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
		System.out.print("savingacc");
	}
} 
	public class 08-SimpleClassObject{
		public static void main(String[] args){
			Savings obj = new Savings();
			obj.bankaccount();
			obj.savingsaccount();
		}
	
	}
