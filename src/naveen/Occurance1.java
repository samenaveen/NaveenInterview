package naveen;

import java.util.HashMap;

public class Occurance1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str="programming";
HashMap<Character,Integer> charcount=new HashMap<>();
for(char c:str.toCharArray()) {
	charcount.put(c,charcount.getOrDefault(c,0)+1);
}
char maxchar=str.charAt(0);
int maxcount=0;
for(char c:charcount.keySet()) {
	if(charcount.get(c)>maxcount) {
		maxcount=charcount.get(c);
		maxchar=c;
	}
}
		System.out.println(maxchar);
	
	
}

	}


