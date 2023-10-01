import java.util.Scanner;


public class PopcornTimer {


	
	public static void main(String[] args) {
		
		int timefor1 = 205;
		
		System.out.println("Welcome to IPopcorn ");
		
		Scanner scanners = new Scanner(System.in);
		
	//Ask the user for full name
		System.out.println("Please enter your first name: ");
		String firstname = scanners.nextLine(); 
		
		System.out.println("Please enter your last name: "); 
		String lastname = scanners.nextLine();
		
	//Ask the user for how many popcorn packs they have
		
		System.out.println("Hello " + firstname + " " + lastname + ", how many Popcorn packs fo you need for today? ");
	
		int packsofpopcorn = scanners.nextInt();
		
	
        int totalsecs = (packsofpopcorn * timefor1 );
        
    //Calculate the number of seconds it needs to pop the packs. 
        int seconds = totalsecs % 60;
        
    //Calculate the number of minutes to pop the packs.    
        int minutes = totalsecs / 60;
        
    //Print message for the user to set the time in seconds  
        System.out.println("Please set the time to " + totalsecs + " seconds");

	//Print message for the user to set the time in minutes and seconds      
        System.out.println("Please set the time to " + minutes + " minuets " + seconds + " seconds");
		
		
		
	}

}
