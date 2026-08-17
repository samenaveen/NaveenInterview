package naveen;

public class nonReaptedCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str="Naveen is power knowlege";
for(int i=0;i<str.length();i++) {
	int count=0;
	for(int j=0;j<str.length();j++) {
		if(str.charAt(i)==str.charAt(j))
		{
			count++;
		}
		}
		if(count==1) {
		System.out.println("print non duplicate character is "  + str.charAt(i));
		break;
	}
}

	}
	}

