package Leetcode;
import java.util.*;

public class SpiralMatrix_LC24 {
	
	public List<Integer> spiralOrder(int[][] matrix) {
	    
        List<Integer> list=new ArrayList<>();

        int colBegin=0;  // columnBegin
        int colEnd=matrix[0].length-1;  // columnEnd
        int rowBegin=0; // rowBegin
        int rowEnd=matrix.length-1;  // rowEnd

        while(colBegin<=colEnd && rowBegin<=rowEnd){
            // traverse 1->3
            for(int i=colBegin; i<=colEnd; i++){
                list.add(matrix[rowBegin][i]);  // matrix[firstRow][smthg]
            }
            rowBegin++; // 4 5 6 secondRow
            
            // Traverse down
            for(int i=rowBegin; i<=rowEnd; i++){
                list.add(matrix[i][colEnd]);  //matrix[smthg][lastColumn]
            }

            colEnd--; // secondLast (column basically at 8)
            
            // Traverse left
            if(rowBegin<=rowEnd){ // checkig for ArrayIndexOutOfBounds
                for(int j=colEnd;j>=colBegin;j--){
                    list.add(matrix[rowEnd][j]);
                }
            }

            rowEnd--;

            if(colBegin<=colEnd){
                for(int j=rowEnd;j>=rowBegin;j--){
                    list.add(matrix[j][colBegin]);
                }
            }
            colBegin++;

        }
            
        return list;
    }

}
