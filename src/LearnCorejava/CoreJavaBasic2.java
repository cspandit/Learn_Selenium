package LearnCorejava;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBasic2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr = {1,2,3,4,5,6,10};
		
		for (int i=0; i<arr.length; i++)
		{
			if(arr[i] % 2 ==0) {
				System.out.println(arr[i]);
				break;
			}
			else {
				System.out.println(arr[i]+" is not even number");
			}
		}

		
		ArrayList<String> x = new ArrayList<String>();
		x.add("pandit");
		x.add("Chandra");
		for (int i =0; i<x.size(); i++) {
			System.out.println(x.get(i));
		}
		
		ArrayList<Integer> y = new ArrayList<Integer>();
		y.add(1);
		y.add(2);
		for (int i =0; i<x.size(); i++) {
			System.out.println(y.get(i));
		}
	}
}
