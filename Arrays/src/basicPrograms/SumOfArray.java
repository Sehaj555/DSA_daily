package basicPrograms;

public class SumOfArray {
	
	static void sum(int[] arr) {
		int sum=0;
		for(int num:arr) {
			sum+=num;
		}
		System.out.println(sum);
	}
	
	public static void main(String[] args) {
		
		int[] arr= {1,2,3,4,5};
		sum(arr);
		
	}

}
