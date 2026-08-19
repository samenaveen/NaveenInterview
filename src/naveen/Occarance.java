package naveen;
import java.util.HashMap;
public class Occarance {

	public static void main(String[] args) {
		String str="naveen loves Automation";
		// TODO Auto-generated method stub
HashMap <Character,Integer> map= new HashMap<Character,Integer>();
for(Character ch:str.toCharArray()) {
	
	if(map.containsKey(ch)) {
		map.put(ch, map.get(ch)+1);
	}
	else {
		map.put(ch, 1);
	}
	
	
}
System.out.println(map);
	}

}
