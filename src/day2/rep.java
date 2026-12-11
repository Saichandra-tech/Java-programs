package day2;

public class rep {
	public static void main(String[] args) {
		int[] a= {8,3,5,3,9,3};
		int key =3;
		int cnt=0;
		for(int i =0;i<a.length;i++) {
			if(a[i]==key) {
				cnt+=1;
			}
		}
		System.out.println(cnt);	
	}
}
