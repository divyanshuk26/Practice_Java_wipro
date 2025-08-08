package Methods;

public class Methods {
	    static void printStaticMessage() {
	        System.out.println("This is a static method.");
	    }
	    void printInstanceMessage() {
	        System.out.println("This is an instance method.");
	    }

	    public static void main(String[] args) {
	       
	    	printStaticMessage(); // static call
	        
	        Methods obj = new Methods();//instance call
	        obj.printInstanceMessage();
	    }
	}
