package stringOperations;

public class append {
	public static void main(String[] args) {
        StringBuffer bill = new StringBuffer();
        
        String item1 = "Pen";
        int price1 = 10;
        int qty1 = 2;
        
        String item2 = "Notebook";
        int price2 = 50;
        int qty2 = 1;

        int total = (price1 * qty1) + (price2 * qty2);
        
        bill.append("Bill\n");
        bill.append(item1 + " = " + qty1 + " => " + (price1 * qty1) + "rs\n");
        bill.append(item2 + " = " + qty2 + " => " + (price2 * qty2) + "rs\n");
        bill.append("------------------\n");
        bill.append("Total:" + total + "rs");

        System.out.println(bill);
    }
}


