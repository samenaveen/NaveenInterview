package naveen;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int i=7887;
int original=i;

int revnum=0;
while(i!=0) {
	revnum=revnum*10+i%10;
	i=i/=10;
}
if(original==revnum) {
	System.out.println("number is+ palindrome");
}
else {
	System.out.println("number is not palindrome");
}
System.out.println("rev "+ revnum);
	}

}
