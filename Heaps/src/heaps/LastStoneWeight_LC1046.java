package heaps;

// array -> stones where stones[i]=weight of a stone

// take 2 heaviest stones and smash them.
// if both stones have equal weight, both are destroyed
// if not then greater weight one survives with weight equal to difference between their weights
// repeat till one 1 stone left

// we use max heap because
// - The largest element is always at index 0
// we can retrieve it in O(1).
// we can remove it in O(log n).
// we can insert a new stone in O(log n)

// if using a normal array, one might have to search through entire array to find max the remove it then repeat and stuff

public class LastStoneWeight_LC1046 {
	
	

}
