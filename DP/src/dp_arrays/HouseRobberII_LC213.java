package dp_arrays;

public class HouseRobberII_LC213 {
	
    public int rob(int[] nums) {

        // can't rob first and last houses together because they are also connected
        // rob first house -> cannot rob last house  index 0->n-2
        // skip first house -> can rob last house  index 1->n-1
        // max of case 1 and case 2 will be the answer

        int n=nums.length;
        if(n==1) return nums[0];
        int case1= robLinear(nums,0,n-2);
        int case2= robLinear(nums,1,n-1);

        return Math.max(case1, case2);      
    }

    public int robLinear(int[] nums, int start, int end){
        int prev2=0;
        int prev1=0;

        for(int i=start;i<=end;i++){
            int pick=nums[i]+prev2;
            int notPick=prev1;
            int current=Math.max(pick, notPick);
            prev2=prev1;
            prev1=current;
        }

        return prev1;
    }

    // nums=[2 3 2 5 4]
    // n=5

    // case1=robLinear(nums, 0, 3)
    // prev2=0, prev1=0
    // i=0, pick=2+0=2, notPick=0, current=max(2,0)=2 => prev2=0 and prev1=2
    // i=1, pick=3+0=3, notPick=2, current=max(3,2)=3 => prev2=2 and prev1=3
    // i=2, pick=2+2=4, notPick=3, current=max(4,3)=4 => prev2=3 and prev1=4
    // i=3, pick=5+3=8, notPick=4, current=max(8,3)=8 => prev2=4 and prev1=8

    // case2=robLinear(nums, 1, 4)
    // prev2=0, prev1=0
    // i=1, pick=3+0=3, notPick=0, current=max(3,0)=3 => prev2=0 and prev1=3
    // i=2, pick=2+0=2, notPick=3, current=max(2,3)=3 => prev2=3 and prev1=3
    // i=3, pick=5+3=8, notPick=3, current=max(8,3)=8 => prev2=3 and prev1=8
    // i=4, pick=4+3=7, notPick=8, current=max(7,8)=8 => prev2=8 and prev1=8

    // case1=8 and case2=8
    // ans=max(8,8) =8

    

}
