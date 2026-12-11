package Code1;

import java.util.ArrayList;
import java.util.List;

public class StringManipulation3 {
	
		
	public static String stringSecondLastWordLastChar(String str) {
		
		String[] strSplit = str.split(" ");
		int index =strSplit.length-2;
		String secondLastWord = strSplit[index];
		String rev ="";
		for(int i=secondLastWord.length()-1; i>=0; i--) {
			rev=rev+secondLastWord.charAt(i);
			break;
			}
		return rev;
	}

	
	public static void main(String[] args) {
		
		String s =stringSecondLastWordLastChar("Saurabh is a good guy");
		System.out.println(s);
		
		String str = "a3b2c1"; // output a1b2c1
		
		List<Character> list = new ArrayList<>();
		
		for(char c:str.toCharArray()) {
			if(Character.isDigit(c)) {
				list.add(c);
			}			
		}
		System.out.println(list);
		
		
		int index = list.size();
		System.out.println(index);

	}

}
