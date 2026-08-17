package naveen;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int number=23850;
int Rev=0;
while(number!=0)
{
	int digit=number%10;
	Rev =Rev*10+ digit;
	number=number/10;
	
		
	}
System.out.println("reversed Number"+ Rev);


	}

}
