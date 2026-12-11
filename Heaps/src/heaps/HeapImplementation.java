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
		
		heap[size]=value;
		int current=size;
	}
	
	
	
}
