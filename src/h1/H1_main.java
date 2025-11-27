package h1;

public class H1_main {

	public static void main(String[] args) {
		int a[] = {1,2,3};
		int b[] = {3,2,1};
		isMirrorArray(a,b);
		System.out.println(isMirrorArray(a,b));
	}
	
	public static boolean isMirrorArray (int a[], int b[]) {
		if (a == null || b == null) return false;
		 if(a.length != b.length) return false;
		 
		 if(a.length == b.length) {
		for (int i = 0; i<a.length; i++) {
			if(a[i] != b[b.length-i-1])
				return false;
		
	}
		 }
		return true;

}
}

