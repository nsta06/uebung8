package h1;

public class H1_main {

    public static void main(String[] args) {
    	Bruch b = new Bruch(8, 12);
        System.out.println("Vorher: " + b.zaehler + "/" + b.nenner);
        b.shorten();
        System.out.println("Nachher: " + b.zaehler + "/" + b.nenner);
       
        Bruch b1 = new Bruch(5, 2);
        Bruch b2 = new Bruch(15, 6); 
        boolean ergebnis = b1.hasSameValueAs(b2);
        System.out.println("5/2 hat den gleichen Wert wie 15/6: " + ergebnis);
    }
}