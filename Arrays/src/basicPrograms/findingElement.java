package basicPrograms;

public class findingElement {
	
	static void find(int[] arr, int target) {
		boolean found=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				System.out.println("element found at index "+i);
				found=true;
				break;
			}
			
		}
		
		if(!found) {
			System.out.println("Element not found");
		}
	}
    
	public static void main(String[] args) {
		int[] arr= {10, 22, 5, 43, 18, 0, -3, 75};
		find(arr,6); // Element not found
		find(arr,18); // element found at index 4
		
	}
}
