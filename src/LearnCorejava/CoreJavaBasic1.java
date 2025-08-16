package LearnCorejava;

public class CoreJavaBasic1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 5;
		char letter = 'c';
		String name = "Chandra";
		float per =  5;
		double interet = 90.33;
		boolean flag = true;
				
		System.out.println(num + letter + name + per + interet+flag);
		
		int [] arr = new int[5];
		int [] arr2 = {1,2,3,4,9,20,34};
		arr[0] = 10;
		arr[4] = 40;
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		
		for(int i=0; i<arr2.length; i++) {
			System.out.println(arr2[i]);
		}
		String[] arr3 = {"chandra", " shekhar", " pandit"};
		String full_name = "";
		for(int i=0;i<arr3.length;i++) {
			full_name = full_name + arr3[i];
		}
		System.out.println(full_name);
		
		String full_name_x = "";
		for(String x:arr3) {
			full_name_x = full_name_x+x;
		}
		System.out.println(full_name_x);
	}
}
