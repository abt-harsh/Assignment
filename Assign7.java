import java.util.ArrayList;
import java.util.Scanner;

public class Assign7 {

	public static void main(String[] args) {
		ArrayList<String>
		colorlist=new ArrayList<>();
		
        colorlist.add("Red");
        colorlist.add("Orange");
        colorlist.add("Green");
        colorlist.add("White");
        colorlist.add("Black");
       System.out.println("Sample "+colorlist);
       Scanner color=new Scanner(System.in);
       System.out.println("Enter Element you want to find ? ");
        String element=color.nextLine();
       
        if (colorlist.contains(element))
        {
        	 System.out.println("Found the Element" +element);
        	 
        }
        else
        {
        	 System.out.println("Elements not found");
        }
        
       
       
       
       
	}

}
