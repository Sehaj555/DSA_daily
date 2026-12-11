package heaps;

// heap is a complete binary tree that follows a specific ordering property
// 2 types - max heap and min heap

// map heap - every parent node is greater than or equal to the child node.
//          - root always the largest element

// min heap - every parent node is smaller than or equal to its children node
//          - smallest element always at root

// A HEAP IS NOT A FULLY SORTED BINARY TREE - For example, in a Max Heap, the left child doesn't necessarily have to be smaller than the right child. Only the parent-child condition matters


// parent=(i-1)/2
// leftChild=2*i+1;
// rightChild=2*i+2;

public class HeapImplementation {

	int[] heap;
	int size;
	int capacity;
	
	HeapImplementation(int capacity){
		this.capacity=capacity;
		heap=new int[capacity];
		size=0;
	}
	
	public void insert(int value) {
		if(size==capacity) {
			System.out.println("Heap is full");
			return;
		}
		
		// insert at the end
		heap[size]=value;
		int current=size;
		size++;
		
		// HeapifyUp
		while(current>0) {
			int parent=(current-1)/2;
			
			if(heap[current]>heap[parent]) {
				// swapping
				int temp=heap[current];
				heap[current]=heap[parent];
				heap[parent]=temp;
				
				current=parent;
			}else {
				break;
			}
	     }
	}
	
	
	public int peek() {
		if(size==0) {
			throw new IllegalStateException("Heap is empty")
		}
	}
	
	public int extractMax() {
		if(size==0) {
			throw new IllegalStateException("Heap is empty");
		}
		
		int max=heap[0];
		heap[0]=heap[size-1];
		size--;
		
		// restore max heap
		heapifyDown(0);
		return max;
	}
	
	private void heapifyDown(int current) {
		while(true) {
			int left=2*current+1;
			int right=2*current+2;
			
			int largest=current;
			
			if(left<size && heap[left]>heap[largest]) {
				largest=left;
			}
			
			if(right<size && heap[right]>heap[largest]) {
				largest=right;
			}
			
			if(largest==current) {
				break;
			}
			
			int temp=heap[current];
			heap[current]=heap[largest];
			heap[largest]=temp;
			
			current=largest;
		}
	}
	
	public int size() {
		return size;
	}
	
	public boolean isEmpty() {
		return size==0;
	}
	
	
	
}
	

