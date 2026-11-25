package basicPrograms;

public class updatingElement {
	
	static void update(int[] arr, int idx, int num) {
		if(idx>arr.length) System.out.println("index out of bounds");
		arr[idx]=num;
	}
	
	public static void main(String[] args) {
		int[] arr= {10, 22, 5, 43, 18, 0, -3, 75};
		
		for(int num:arr) {
			System.out.print(num+" "); // 10 22 5 43 18 0 -3 75
		}
		
		System.out.println(arr); // [I@7106e68e
		update(arr,2,30);
		
		for(int num:arr) {
			System.out.print(num+" "); // 10 22 30 43 18 0 -3 75 
		}
	}
}
