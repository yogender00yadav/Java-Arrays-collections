package Arrays_collections;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class FindMissingNumsInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Find Missing Numbers in array");
		try(Scanner scanner= new Scanner(System.in)){
			System.out.println(" Enter array of numbers \",\" Seperated : ");
			String[]  Numbers= scanner.nextLine().split(",");
			int[] Nums= Arrays.stream(Numbers).mapToInt(Integer::parseInt).toArray();
			int maxNum= Arrays.stream(Nums).max().getAsInt();
			int minNum= Arrays.stream(Nums).min().getAsInt();
			
			HashSet<Integer> numSet=new HashSet<>();
			
			for(int i: Nums) {
				numSet.add(i);
			}
			
			List<Integer> missingNumList= new ArrayList<>();
			for(int j= minNum+1;j<maxNum ;j++) {
				if(numSet.add(j)) {
					missingNumList.add(j);
				}
			}
			System.out.println("Missing nums are :"+missingNumList );
 			
		}

	}

}
