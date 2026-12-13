// Multilevel inheritance
// Organized from the uploaded Java practice notes.

class Account 
{ 
	void deposit() 
	{ 
		System.out.println("Account"); 
	} 
} 
class Savingaccount extends Account
{
	@Override 
	void deposit()
	{ 
		System.out.println("Savings Account");
		}
}
class Currentaccount extends Account
{
	@Override 
	void deposit()
	{ 
		System.out.println("Current Account"); 
	}
}
public class 10-MultilevelInheritance{ 
	public static void main(String[] args) { 
		Account obj=new Savingaccount(); 
		obj.deposit(); 
		} 
	}
