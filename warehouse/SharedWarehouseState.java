package warehouse;

import java.net.*;
import java.io.*;

public class SharedWarehouseState {

    private boolean accessing = false; // true if a thread has a lock
    private int threadsWaiting = 0;    // number of waiting threads
    private int apples;
    private int oranges;

    // Constructor
    public SharedWarehouseState() {
        this.apples = 1000;
        this.oranges = 1000;
    }

    // Acquire lock
    public synchronized void acquireLock() throws InterruptedException {
        Thread me = Thread.currentThread();
        System.out.println(me.getName() + " is attempting to acquire a lock!");
        threadsWaiting++;
        while (accessing) {
            System.out.println(me.getName() + " waiting as another thread is accessing...");
            wait();
        }
        threadsWaiting--;
        accessing = true;
        System.out.println(me.getName() + " got the lock!");
    }

    // Release lock
    public synchronized void releaseLock() {
        accessing = false;
        notifyAll();
        Thread me = Thread.currentThread();
        System.out.println(me.getName() + " released the lock!");
    }

    public synchronized String processInput(String myThreadName, String theInput) {

		System.out.println(myThreadName + " received " + theInput);
		String theOutput = null;

		String[] parts = theInput.split(" ");

		
		String Input = parts[0]; 
		String Fruit = null;     
		int amount = 0;   
		if (parts.length > 1) {
			Fruit = parts[1];     
		}

		
		if (parts.length > 2) {
				amount = Integer.parseInt(parts[2]); 
		}
		
	

		//CUSTOMER A 
		if (myThreadName.equals("CustomerA") && (Fruit.equalsIgnoreCase("APPLES") || Fruit.equalsIgnoreCase("ORANGES")) ) { // check if customer and if its fruit

			
			if (Input.equalsIgnoreCase("CHECK") &&  Fruit.equalsIgnoreCase("APPLES")) {
				theOutput = "CustomerA checking  Apples = " + apples;
				System.out.println(theOutput);
				return theOutput;
			}
			
			
			else if (Input.equalsIgnoreCase("CHECK") && Fruit.equalsIgnoreCase("ORANGES")) {
				theOutput = "CustomerA checking Oranges = " + oranges;
				System.out.println(theOutput);
				return theOutput;
			}
			

		
			else if (Input.equalsIgnoreCase("BUY") && Fruit.equalsIgnoreCase("APPLES")) {
				
				if (amount > apples) {
					return ("Requested apples more than total apples add more ");}
					
				apples = apples - amount;

				theOutput = "CustomerA bought  " + amount + " apples " + " the stock is now " + apples;
				
				System.out.println(theOutput);
				return theOutput;
				
				
			}
			
		else if (Input.equalsIgnoreCase("BUY") && Fruit.equalsIgnoreCase("ORANGES")) {
				
				if (amount > oranges) {
					return ("Requested Oranges more than total Oranges add more ");}
				oranges = oranges - amount;

				theOutput = "CustomerA bought " + amount + " oranges " + " The stock is now " + oranges;
				System.out.println(theOutput);
				return theOutput;
			}
		
		}

		//customer B 
		else if (myThreadName.equals("CustomerB") && (Fruit.equalsIgnoreCase("APPLES") || Fruit.equalsIgnoreCase("ORANGES"))) {

			
		
			if (Input.equalsIgnoreCase("CHECK") &&  Fruit.equalsIgnoreCase("APPLES")) {
				theOutput = "CustomerB checking  Apples = " + apples;
				System.out.println(theOutput);
				return theOutput;
			}
			
			
		
			if (Input.equalsIgnoreCase("CHECK") &&  Fruit.equalsIgnoreCase("ORANGES") ) {
				theOutput = "CustomerB checking Oranges = " + oranges;
				System.out.println(theOutput);
				return theOutput;
			}

		
						else if (Input.equalsIgnoreCase("BUY") && Fruit.equalsIgnoreCase("APPLES")) {
							
							if (amount > apples) {
								return ("Requested apples more than total apples add more ");}
								
							apples = apples - amount;

							theOutput = "CustomerB bought  " + amount + " apples " + " the stock is now " + apples;
							
							System.out.println(theOutput);
							return theOutput;
							
							
						}
			
			
			else if (Input.equalsIgnoreCase("BUY") &&  Fruit.equalsIgnoreCase("ORANGES") ) {
				
				if (amount > oranges) {
					return ("Requested Oranges more than total Oranges, add more ");}
				oranges = oranges - amount;

				theOutput = "CustomerB bought " + amount + " oranges " + "The stock is now "+ oranges;
				System.out.println(theOutput);
				return theOutput;
			}
		}

	//SUPPLIER
		else if (myThreadName.equalsIgnoreCase("Supplier") && (Fruit.equalsIgnoreCase("APPLES") || Fruit.equalsIgnoreCase("ORANGES")) ) {

			
			if (Input.equalsIgnoreCase("CHECK") && Fruit.equalsIgnoreCase("APPLES")) {
				theOutput = "Apples are  " + apples;
				System.out.println(theOutput);
				return theOutput;
			}
			
		
			if (Input.equalsIgnoreCase("CHECK") && Fruit.equalsIgnoreCase("ORANGES")) {
				theOutput = "Oranges are " + oranges;
				System.out.println(theOutput);
				return theOutput;
			}

			
			else if (Input.equalsIgnoreCase("ADD") && (Fruit.equalsIgnoreCase("APPLES") || Fruit.equalsIgnoreCase("ORANGES")) ) {

				

				if (Input.equalsIgnoreCase("ADD") && Fruit.equalsIgnoreCase("APPLES")) {
					apples = apples + amount;

					theOutput = "Supplier added " + amount + " apples. " + " The apples are now " + apples;
					System.out.println(theOutput);
					return theOutput;
				}
				
                 
				else if (Input.equalsIgnoreCase("ADD") && Fruit.equalsIgnoreCase("ORANGES")) {
					oranges = oranges + amount;

					theOutput = "Supplier added " + amount + " oranges. "+ " The oranges are now " + oranges;
					System.out.println(theOutput);
					return theOutput;
				}

				return "ERROR: Supplier can only add APPLES or ORANGES.";
			}
		}

		theOutput = "Request is wrong.";
		System.out.println(theOutput);
		return theOutput;
	}

}
