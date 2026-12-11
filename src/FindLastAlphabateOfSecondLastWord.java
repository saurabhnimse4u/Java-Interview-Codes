
public class FindLastAlphabateOfSecondLastWord {

	public static void main(String[] args) {
		String str = "Auto-generated method kdmkdmkds stub";

		String[] strArray = str.split(" ");
        int secondLast = strArray.length - 2;
		String secondLastWork = strArray[secondLast];
		String rev =new StringBuilder(secondLastWork).reverse().toString();
		System.out.println(rev);
		
		for (int i = secondLastWork.length() - 1; i >= 0; i--) {
			rev = rev + secondLastWork.charAt(i);
			break;
		}
		System.out.println(rev);
	}
}
