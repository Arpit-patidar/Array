package frequencyOfEle07_01_26;

public class pairOftwoEle {
public static void main(String[] args) {
	int[]a= {1,-1,2,-5,4,5};
	sum(a, 6);
}
public static void sum(int[]a,int ele) {
	for (int i = 0; i < a.length; i++) {
		for (int j = 0; j < a.length; j++) {
		if(a[i]+a[j]==ele)
			System.out.println(a[i]+","+a[j]);
		}
	}
}
}
