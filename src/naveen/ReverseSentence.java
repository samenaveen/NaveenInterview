package naveen;

//import java.util.Stack;

public class ReverseSentence {

	//private static String[][] charAt;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str="Selenium is power and super easy";
String rev=" ";
String[] word=str.split(" ");
/*
 * Stack<String> stack=new Stack<>(); String [] words=str.split(" "); for
 * (String word : words) { stack.push(word); } //String reverse=" "; while
 * (!stack.isEmpty()) { System.out.print(stack.pop()+ " "); }
 */
for(int i=word.length-1;i>=0;i--) {
	rev+=word[i]+ "";
}
System.out.println("reverse sentence"+ rev+ " ");
}
	}
	


	


