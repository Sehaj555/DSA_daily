package basicPrograms;

public class Access {
	
	static void access(int[] arr, int idx) {
		if(idx>arr.length) {
			System.out.println("Index out of bounds");
		}else {
			System.out.println(arr[idx]);
		}
	}
	
	public static void main(String[] args) {
		int[] arr= {10, 22, 5, 43, 18, 0, -3, 75};
		access(arr,6); // -3
		
	}

}
