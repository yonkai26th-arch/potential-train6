package h3;

public class H3_main {
	public static void main(String[] args) {
		int a[] = {1,2,3,4}, b[] = {3,2,4,1};
		System.out.println(isMirrorArray(a,b));
		
	}
	
	public static boolean isMirrorArray (int a[], int b[]) {
		if (a == null || b == null) return false;
		 if(a.length != b.length) return false;
		 int tmp = 0;
		
		 for (int i = 0; i < a.length; i++) {
		        tmp = a[i];

		        int countA = 0;
		        int countB = 0;

		        
		        for (int j = 0; j < a.length; j++) {
		            if (a[j] == tmp) countA++;
		        }

		        
		        for (int j = 0; j < b.length; j++) {
		            if (b[j] == tmp) countB++;
		        }

		        if (countA != countB) return false;
		    }
		 
		return true;



}
}
