package dp_arrays;

public class RodCuttingProblem {
	
public int cutRod(int[] price) {
        
        int[] lens=new int[price.length];
        for(int i=0;i<lens.length;i++){
            lens[i]=i+1;
        }
        
        int N=lens.length;
        
        int[][] t= new int[N+1][N+1];
        
        for(int i=0;i<N+1;i++){
            for(int j=0;j<N+1;j++){
                if(i==0||j==0) t[i][j]=0;
            }
        }
        
        for(int i=1;i<N+1;i++){
            for(int j=1;j<N+1;j++){
                if(lens[i-1]<=j){
                    t[i][j]=Math.max(price[i-1]+t[i][j-lens[i-1]], t[i-1][j]);
                }else{
                    t[i][j]=t[i-1][j];
                }
            }
        }
        return t[N][N];
    }

}
