package project1;

public class Restauranttable {
	int tableno;
	int seats;
	String reserved;
	
	static Restauranttable R = new Restauranttable();
	
	static String restaurantname = "one 8";

	void reservetable () {
		System.out.println("Table is reserved");
	}
	void Cancelreservation() {
		System.out.println("reservation cancelled");
	}
	void tabledetils() {
		System.out.println("restaurant name is   "+restaurantname);
		System.out.println("Tableno"+R.tableno);
		System.out.println("seats"+R.seats);
	}
	static void changename() {
		String restaurentname="tulipst";
		System.out.println("changed restaurent name is:  "+restaurentname);
	}
//    static void displaytable() {
//    	
//    	System.out.println("changed name is:   "+restaurantname);
//    }
//	
	
	
	
	public static void main(String[] args) {
		R.tableno = 1;
		R.seats = 4;
		
		R.tabledetils();
		R.changename();
		R.reservetable();
		System.out.println("***********___________________**************");
		
		R.tableno = 2;
		R.seats = 4;
		R.tabledetils();
		R.changename();
		R.Cancelreservation();
		
	}

}
