package h2;

import java.util.ArrayList;

public class Bus {
	private ArrayList<Passenger> passengers; 
	
	public Bus() {
		passengers = new ArrayList<>(); 
	}
	
	public void enterBus(Passenger p) {
		passengers.add(p); 
	}
	
	private void exitBus() {
		for (int i = passengers.size() - 1; i >= 0; i--) {
			Passenger p = passengers.get(i); 
			
			if (p.getVisited() == p.getPlanned()) {
				passengers.remove(i);
			}
		}
	}
	
	public void nextStop(Passenger[] boarding) {
		for (int i = 0; i < passengers.size(); i++) {
			Passenger p = passengers.get(i); 
			p.incrementVisited();
		}
		
		exitBus(); 
		
		for (int i = 0; i < boarding.length; i++) {
			passengers.add(boarding[i]);
		}
	}
	
	public void nextStop() {
		nextStop(new Passenger[0]);
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> withoutTicket = new ArrayList<>(); 
		
		for (int i = passengers.size() - 1; i >= 0; i--) {
			Passenger p = passengers.get(i); 
			
			if (!p.hasTicket()) {
				withoutTicket.add(0, p); 
				passengers.remove(i); 
			}
		}
		
		return withoutTicket;
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		for (int i = 0; i < passengerNames.length; i++) {
			String searchName = passengerNames[i];
			
			for (int j = 0; j < passengers.size(); j++) { 
				Passenger p = passengers.get(j);
				if(p.getName().equals(searchName)) {
					otherBus.enterBus(p);
					passengers.remove(j);
					break;
				}
			}
		}
	}
	
	public void printPassengers() {
		System.out.print("Passagiere im Bus: ");
		if (passengers.size() == 0) {
			System.out.println("(leer)"); 
		} else {
			for (int i = 0; i < passengers.size(); i++) {
				System.out.print(passengers.get(i).getName());
				if ( i < passengers.size() - 1) {
					System.out.print(", ");
				}
			}
			System.out.println(); 
		}
	}

}
