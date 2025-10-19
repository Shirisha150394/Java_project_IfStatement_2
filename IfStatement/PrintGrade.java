package IfStatement;

public class PrintGrade {


	public static void main(String[] args) {
			int Maths=90;
			int Science=75;
			int English=88;
			if(Maths<=35)
			{
				System.out.println("Failed due to low Score in Maths ");
				
	}
			else if (Science<=35)
			{ 
				System.out.println("Failed due to low Score in Science");
			}
			else if (English<=35)
			{
				System.out.println("Failed due to low Score in English");
			
			}
			int Total = Maths+Science+English;
			int Average = Total/3;
			
			System.out.println("Average is :" +Average);
			String grade ="A";
			if (Average >=90)
			{
				System.out.println("Grade is A+");
			}
			
			else if (Average >=75)
			{
				System.out.println("Grade is A ");
			}
			else if (Average >=60)
			{
				System.out.println("Grade is B");
			}
			else if (Average >=40)
			{
				System.out.println("Grade is C");
			}
			else if (Average<=40)
			{
				System.out.println("Failed");
				
			}
			System.out.println("Grade: " +grade);
			switch(grade)
			{
			case "A+" :System.out.println("Excellent Performance!");
			break;
			case "A" :System.out.println("Excellent Performance!");
			break;
			case "B" :System.out.println("Keep Improving");
			break;
			case "C" :System.out.println("Keep Improving");
			break;
			
			}
	}
}