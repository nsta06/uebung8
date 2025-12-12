package h1;

public class Bruch {
	public int zaehler;
	public int nenner;
	
	public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler; 
        this.nenner = nenner;
    }
	
	private int ggT (int x, int y) {
	int a = x;
    int b = y;
    while(b != 0){
    int r = a % b;
    	a = b;
    	b = r;
    }
    return a;
}
	public void shorten () {
		int teiler = ggT(this.zaehler, this.nenner);
		this.zaehler = this.zaehler / teiler;
		this.nenner = this.nenner / teiler;
	}
	public boolean hasSameValueAs(Bruch b) {
		
		int produkt1 = this.zaehler * b.nenner;
		int produkt2 = b.zaehler * this.nenner;		
		
	if (produkt1 == produkt2) {
		return true;
	} else {
		return false;
	}
	}
	}
