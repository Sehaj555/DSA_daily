package questions;

public class SwapPrimeIndices {
	
	public boolean isPrime(int n) {
		if(n<2) {
			return false;
		}
		for(int i=2;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}
	
	public void swapPrimeIndices() {
		int[] indices=new int[size];
		int count=0;
		
		for(int i=0;i<size;i++) {
			if(isPrime(i)) {
				indices[count++]=i;
			}
		}
		
		int left=0;
		int right=count-1;
		while(left<right) {
			int i=(front+indices[left]) % capacity;
			int j=(front+indices[right]) % capacity;
			
			int temp=queue[i];
			queue[i]=queue[j];
			queue[j]=temp;
			
			left++;
			right--;
		}
	}
	
	
//===================================================================

public void swapPrimeIndices() {

    Node[] nodes = new Node[size];
    Node temp = front;

    // Store node references
    for (int i = 0; i < size; i++) {
        nodes[i] = temp;
        temp = temp.next;
    }

    int left = 0;
    int right = size - 1;
    while (left < right) {
        // Find left prime index
        while (left < right && !isPrime(left)) {
            left++;
        }
        // Find right prime index
        while (left < right && !isPrime(right)) {
            right--;
        }

        if (left < right) {

            int value = nodes[left].data;
            nodes[left].data = nodes[right].data;
            nodes[right].data = value;

            left++;
            right--;
        }
    }
}


//tree level order traversal 
//preorder postorder inorder.
//level wise print elements
//X infix -> postfix
//evaluate postfix
//evaluate prefix
//queue reverse 
//even and odd indices
//X balanced paranthesis  valid paranthesis
//X same trees
//level order mein har level ka sum nikaalna 


}
