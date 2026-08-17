package naveen;

public class Reversewords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str="i love java programming java";

String[] word=str.split(" ");
for(int i=0;i<word.length;i++) {
	int count=0;
	for(int j=i+1;j<word.length;j++) {
		if(word[i].equals(word[j]))
		{
			count++;
		}}
	if(count>0) {
		String revstr=" ";
		for (int k=word[i].length()-1;k>=0;k--) {
			revstr +=word[i].charAt(k);
		}
	System.out.print(revstr+ " ");
	
	}
	else {
		System.out.print(word[i] + " ");
	}
	}
}

	}


