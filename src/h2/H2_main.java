package h2;

import java.util.ArrayList;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("=== Bus Simulation Start ==="); 
		System.out.println(); 
		
		Bus bus = new Bus(); 
		
		Passenger anna = new Passenger("Anna", 2, true); 
		Passenger ben = new Passenger("Ben", 1, false); 
		Passenger clara = new Passenger("Clara", 3, true); 
		
		bus.enterBus(anna);
		bus.enterBus(ben);
		bus.enterBus(clara);
		
		System.out.println("--- Nach Einsteigen ---");
		bus.printPassengers(); 
		
		bus.nextStop();
		System.out.println(); 
		System.out.println("--- Nach Station 1 ---");
		bus.printPassengers(); 
		
		bus.nextStop(); 
		System.out.println(); 
		System.out.println("--- Nach Station 2 ---");
		bus.printPassengers();
		
		System.out.println(); 
		System.out.println("=== Zweiter Bus Test ===");
		System.out.println(); 
		
		Bus bus2 = new Bus(); 
		Passenger p1 = new Passenger("Max", 2, true); 
		Passenger p2 = new Passenger("Lisa", 2, false); 
		Passenger p3 = new Passenger("Tom", 2, false); 
		
		bus2.enterBus(p1);
		bus2.enterBus(p2);
		bus2.enterBus(p3);
		
		System.out.println("--- Vor Ticketkontrolle ---"); 
		bus2.printPassengers(); 
		
		ArrayList<Passenger> ohneTicket = bus2.findPassengersWithoutTickets();
		System.out.println(); 
		System.out.println("--- Passagiere ohne Ticket (entfernt) ---");
		for (int i = 0; i < ohneTicket.size(); i++) {
			System.out.println(ohneTicket.get(i).getName());
		}
		
		System.out.println(); 
		System.out.println("--- Nach Ticketkontrolle ---"); 
		bus2.printPassengers(); 
		
		System.out.println(); 
		System.out.println("=== Transfer Test ==="); 
		System.out.println(); 
		Bus busA = new Bus (); 
		Bus busB = new Bus (); 
		
		Passenger anna2 = new Passenger("Anna", 5, true); 
		Passenger ben2 = new Passenger("Ben", 5, true); 
		Passenger clara2 = new Passenger("Clara", 5, true); 
		
		busA.enterBus(anna2); 
		busA.enterBus(ben2);
		busA.enterBus(clara2);
		
		System.out.println("Bus A vor Transfer:"); 
		busA.printPassengers();
		System.out.println("Bus B vor Transfer:"); 
		busB.printPassengers(); 
		
		busA.transferPassengers(busB, new String[]{"Anna", "Clara"});
		
		System.out.println(); 
		System.out.println("Bus A nach Transfer:"); 
		busA.printPassengers(); 
		System.out.println("Bus B nach Transfer:"); 
		busB.printPassengers(); 
		
		System.out.println(); 
		System.out.println("=== Bus Simulation Ende ===");	
	}

}
