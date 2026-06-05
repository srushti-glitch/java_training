package collectionframework;


	
	import java.util.ArrayList;

	public class RetreiveElement {
	    public static void main(String[] args) {
	        ArrayList<String> fruits = new ArrayList<>();

	        fruits.add("Apple");
	        fruits.add("Banana");
	        fruits.add("Mango");

	        // Retrieve element at index 1
	        String element = fruits.get(1);

	        System.out.println("Element at index 1: " + element);
	    }
	

}
