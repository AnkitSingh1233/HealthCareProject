package SimpleJAva;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import antlr.collections.List;

interface A{
	public String m1();
	
	
}

public class ExceptionClass {

	
	
	public static void main(String[] args) {


		
		for(int i=0;i<5;i++) {
			
			for(int j=2*(5-i--);j>0;j--) {
				System.out.print(" ");
				
			}
			for(int j=0;j<i;j++) {
				System.out.print("*");
			}
			
			System.out.println();
			
		}
		
		
		
		
		
		//map.entrySet().stream().sorted((o1,o2)->o2.
		
	//java.util.List<String> list=new ArrayList<>();
   //list.add("Hello");
   //list.add("aaa");
   //list.stream().sorted((o1,o2)->o2.compareTo(o1)).forEach(System.out::println);
		
//Map<String, String> map=list.stream().collect(Collectors.toMap((t)->t.toString(),(t)->t.toString()));
		
		//map.entrySet().forEach(System.out::println);
		//map.entrySet().stream().collect(Collectors.toList()).forEach(System.out::println);
		
		   

		

		
		
	
		
		/*String s = "java Language";
		char[] arr = s.toCharArray();
		String rev = "";
		for (int i = 0; i < arr.length; i++) {
			int k = i;
			while (i < arr.length && arr[i]!= ' ') {
				i++;
			}
			int j = i - 1;
			while (k <= j) {
				rev = rev + arr[j];
				j--;

			}
			rev = rev + " ";

		}
		System.out.println(rev);

	}*/
		
		
	
		

		
	}
}
