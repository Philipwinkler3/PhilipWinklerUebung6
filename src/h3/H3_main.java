package h3;

public class H3_main {

	public static void main(String[] args) {
		System.out.println(compareArraysVal(new int[] {1,2,3,2}, new int[] {1,2,3,3}));

	}
	public static boolean compareArraysVal(int[] a,int[] b) {
		
		if(a.length!=b.length) {
			return false;
		}
		
		for(int i=0; i<a.length; i++) {
			
			int wert = a[i];
			
			int zählenA=0;
			int zählenB=0;
			for(int j=0; j<a.length;j++) {
				if(wert==a[j]) {
					zählenA ++; 
				}
				
				
			}
			for(int j=0; j<a.length;j++) {
				if(wert==b[j]) {
					zählenB++;
				}
			}
			if(zählenA!=zählenB) {
				return false;
			};
			
			
			
		}
		
		return true;
		
	}

}
