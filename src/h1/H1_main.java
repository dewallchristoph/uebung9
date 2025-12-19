package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PrioListe liste = new PrioListe(); 
		
		Patient a = new Patient("Anna", 1); 
		Patient b = new Patient("Ben", 10); 
		Patient c = new Patient("Clara", 5); 
		
		liste.addPatient(a);
		liste.addPatient(b); 
		liste.addPatient(c); 
		
		Patient d = new Patient("David", 7); 
		liste.addPatient(d);
		
		System.out.println("David ist an Position: " + liste.getPosition(d)); 
		
		Patient next = liste.getNextPatient(); 
		System.out.println("Nächster Patient: " + next.getName());
		
		System.out.println("Position von D jetzt: " + liste.getPosition(d));
	}

}
