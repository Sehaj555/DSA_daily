package arrays;

//  1 -> "A", 26 -> "Z", 27 -> "AA", 28 -> "AB", and so on.
public class ExcelSheetColumnTile {
	
	 public String convertToTitle(int columnNumber) {
	        
	        StringBuilder sb=new StringBuilder();
	        while(columnNumber>0){
	            columnNumber--;
	            int rem=columnNumber%26;
	            sb.append((char)('A'+rem));
	            columnNumber/=26;
	        }
	        return sb.reverse().toString();
	    }

}
