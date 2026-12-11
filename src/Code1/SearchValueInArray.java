package Code1;

public class SearchValueInArray {

	public static void main(String[] args) {
		
		int a[]= {12,10,22,312,31};
		int value =121;
		boolean found=false;
		
		for(int i=0;i<=a.length-1;i++) {
			if(value==a[i]) {
				System.out.println("Yes value present: "+a[i]);
				found=true;
				break;
			}
		}
			if(!found) {
				System.out.println("Not present");
			}
		}

	}

