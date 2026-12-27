//Algorithm
//1. Start the program.
//2. Declare an integer variable outerVar and initialize it to 10 (its scope and lifetime begin here and last until the end of the main method).
//3. Check the condition: is outerVar > 5?
//4. If true:
	//• Declare an integer variable innerVar and initialize it to 20 (its scope is limited to this if block).
	//• Calculate the sum outerVar + innerVar and print "Inside block: " followed by the result (30).
	//• End the if block (innerVar goes out of scope and its lifetime ends here).
//5. Print "Outside block: " followed by the value of outerVar (10).
//6. Stop the 
class D1P9Scope {
    public static void main(String[] args){
        int outerVar = 10;
        if(outerVar >5){
            int innerVar = 20;
            System.out.println("Inside block: " + (outerVar + innerVar));
        }
        System.out.println("Outside block: " + outerVar);
    }
}
