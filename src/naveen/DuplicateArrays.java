package naveen;

//import java.util.HashSet;

public class DuplicateArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr= {23,22,19,28,28,23,9};
for (int i=0;i<arr.length;i++) {
	for (int j=i+1;j<arr.length;j++) {
		if(arr[i]==arr[j]) {
			System.out.println(arr[i]);
		}
			
	}
}







/*
 * HashSet<Integer> set=new HashSet<>(); for(int num: arr) { set.add(num); }
 */
	//System.out.println("non Duplicates numbers "+ count);

	}

}
