package basicPrograms;

// no capacity given

// Initial:  10  20  30  40

// i = 3:    10  20  30  30
//                   ↑
// i = 2:    10  20  25  30
//                   ↑

public class InsertionInArray {
	
	static void insertInArr(int[] arr, int index, int val) {
		for(int i=arr.length-1;i>index;i--) {
			arr[i]=arr[i-1];
		}
		
		arr[index]=val;
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
	
	static void insertPositionWise(int[] arr, int pos, int val) {
	 // index=pos-1;
		
		for(int i=arr.length-1;i>pos-1;i--) {
			arr[i]=arr[i-1];
		}
		
		arr[pos-1]=val;
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
	}
	
	static void newArrInsert(int[] arr, int index, int val) {
		
		int[] newArr=new int[arr.length+1];
		
		for(int i=0;i<index;i++) {
			newArr[i]=arr[i];
		}
		
		newArr[index]=val;
		
		for(int i=index;i<arr.length;i++) {
			newArr[i+1]=arr[i];
		}
		
		for(int i=0;i<newArr.length;i++) {
			System.out.print(newArr[i]+" ");
		}
		
	}
	
	static void insertCapacityGiven(int[] arr, int index, int val) {
		
		
		
	}
	
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40};
		
		int size = 4;
		int index = 2;
		int value = 25;
		
		
		insertInArr(arr,2,25);
		System.out.println();
		
		insertPositionWise(arr,2,25);
		System.out.println();
		
		int[] arr2 = {10, 20, 30, 40};
		newArrInsert(arr2,2,25);
		
		
	}

}
