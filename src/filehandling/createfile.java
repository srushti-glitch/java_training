package filehandling;

	import java.io.File;       // Import the File class
	import java.io.IOException; // Import IOException to handle errors

	public class createfile {
	  public static void main(String[] args) {
	    try {// Create File object
	      File myObj = new File("employee.txt"); 
	      // Try to create the file
	      if (myObj.createNewFile()) {       
	        System.out.println("File created: " + myObj.getName());
	      } else {
	        System.out.println("File already exists.");
	      }
	    } catch (IOException e) {
	      System.out.println("An error occurred.");
	      e.printStackTrace(); // Print error details
	    }
	  }
	}


