package p3;

public class P3_main {

	public static void main(String[] args) {
		System.out.println(methode(new int[] {1,-4,-5,-2}));
	}

	public static int methode(int[] a) {
		int max = -1;
		int k = a.length;
		
		
		for (int i = 0; i < k; i++) {
			for (int j = i+1; j < k; j++) {
				if (a[Math.abs(j)] > a[Math.abs(i)]) {
					max = a[j];
				}
			}
		}
		return max;
	}

}
