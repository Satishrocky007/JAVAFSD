package Day5;

import java.time.LocalDate;
import java.time.Period;

import Day2.Person;


public class ModifyPersonDetails extends Person{
	
	
	int calAge(int year,int month,int day)
	{
		LocalDate dob=LocalDate.of(year, month, day);
		return Period.between(dob, LocalDate.now()).getYears();
	}
	
	String getFullName()
	{
		return getfirstName()+" "+getfirstName();
	}
	
	void display(int year,int month,int day)
	{
		System.out.println("FullName:"+getFullName());
		System.out.println("Age:"+calAge(year,month,day));
	}
	
	public static void main(String[] args)
	{
		ModifyPersonDetails m=new ModifyPersonDetails();
		m.setfirstName("Satish");
		m.setfirstName("Rocky");
		m.display(2000,8, 03);
		
	}

}