package LearnCorejava;

public class CoreJavabasic3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "My Name is chandra";
		String [] words = s.split(" ");
		for(int i = 0; i< words.length; i++) {
			System.out.println(words[i]);
		}
		System.out.println("***************************");
		for(String word: words) {
			System.out.println(word);
		}
		System.out.println("***************************");
	
		String name = "Chandra";
		for (int j=name.length()-1; j>=0; j--) {
			
			System.out.println(name.charAt(j));
			
		}
		String y = CoreJavaBasicMthods.get_data();
		System.out.println(y);

	}

}
