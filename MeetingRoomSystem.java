package meetingRoom;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
	 
	// ---------------- ABSTRACT CLASS ----------------
	 
	abstract class MeetingRoom {
	    private String roomId;
	    private String organizerName;
	    private String bookingDate;
	    private int durationHours;
	    private double baseRate;
	 
	    public MeetingRoom(String roomId, String organizerName, String bookingDate, int durationHours, double baseRate) {
	        this.roomId = roomId;
	        this.organizerName = organizerName;
	        this.bookingDate = bookingDate;
	        this.durationHours = durationHours;
	        this.baseRate = baseRate;
	    }
	 
	    // Encapsulation: Getters / Setters
	    public String getRoomId() { return roomId; }
	    public void setRoomId(String roomId) { this.roomId = roomId; }
	 
	    public String getOrganizerName() { return organizerName; }
	    public void setOrganizerName(String organizerName) { this.organizerName = organizerName; }
	 
	    public String getBookingDate() { return bookingDate; }
	    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
	 
	    public int getDurationHours() { return durationHours; }
	    public void setDurationHours(int durationHours) { this.durationHours = durationHours; }
	 
	    public double getBaseRate() { return baseRate; }
	    public void setBaseRate(double baseRate) { this.baseRate = baseRate; }
	 
	    // Abstract Methods (Abstraction)
	    public abstract double calculateCost();
	    public abstract void displayDetails();
	}
	 
	// ---------------- SUBCLASSES ----------------
	 
	class SmallRoom extends MeetingRoom {
	    private int maxCapacity;
	 
	    /*public SmallRoom(String roomId, String organizer, String date, int hours, double rate, int maxCapacity) {
	        super(roomId, organizer, date, hours, rate);
	        this.maxCapacity = maxCapacity;
	    }*/
	    
	 
	    public SmallRoom(String roomId, String organizerName, String bookingDate, int durationHours, double baseRate,
				int maxCapacity) {
			super(roomId, organizerName, bookingDate, durationHours, baseRate);
			this.maxCapacity = maxCapacity;
		}


		@Override
	    public double calculateCost() {
	        return getBaseRate() * getDurationHours();
	    }
		
	 
	    @Override
	    public void displayDetails() {
	        System.out.println("=== Small Room ===");
	        System.out.println("Room ID: " + getRoomId());
	        System.out.println("Organizer: " + getOrganizerName());
	        System.out.println("Date: " + getBookingDate());
	        System.out.println("Duration: " + getDurationHours() + " hrs");
	        System.out.println("Max Capacity: " + maxCapacity);
	        System.out.println("Total Cost: " + calculateCost());
	    }
	}
	 
	class MediumRoom extends MeetingRoom {
	    private boolean hasProjector;
	    
	    
	 
	    /*public MediumRoom(String roomId, String organizerName, String bookingDate, int durationHours, double baseRate,
				boolean hasProjector) {
			super(roomId, organizerName, bookingDate, durationHours, baseRate);
			this.hasProjector = hasProjector;*/
		}

		public MediumRoom(String roomId, String organizer, String date, int hours, double rate, boolean projector) {
	        super(roomId, organizer, date, hours, rate);
	        this.hasProjector = projector;
	    }
	 
	    @Override
	    public double calculateCost() {
	        return getBaseRate() * getDurationHours() + (hasProjector ? 100 : 0);
	    }
	 
	    @Override
	    public void displayDetails() {
	        System.out.println("=== Medium Room ===");
	        System.out.println("Room ID: " + getRoomId());
	        System.out.println("Organizer: " + getOrganizerName());
	        System.out.println("Date: " + getBookingDate());
	        System.out.println("Duration: " + getDurationHours());
	        System.out.println("Projector: " + (hasProjector ? "Yes" : "No"));
	        System.out.println("Total Cost: " + calculateCost());
	    }
	}
	 
	class LargeRoom extends MeetingRoom {
	    private boolean hasVideoConference;
	    private boolean cateringIncluded;
	 
	    public LargeRoom(String roomId, String organizer, String date, int hours, double rate,
	                     boolean vc, boolean catering) {
	        super(roomId, organizer, date, hours, rate);
	        this.hasVideoConference = vc;
	        this.cateringIncluded = catering;
	    }
	 
	    @Override
	    public double calculateCost() {
	        double vcFee = hasVideoConference ? 200 : 0;
	        double cateringFee = cateringIncluded ? 50 * getDurationHours() : 0;
	        return getBaseRate() * getDurationHours() + vcFee + cateringFee;
	    }
	 
	    @Override
	    public void displayDetails() {
	        System.out.println("=== Large Room ===");
	        System.out.println("Room ID: " + getRoomId());
	        System.out.println("Organizer: " + getOrganizerName());
	        System.out.println("Date: " + getBookingDate());
	        System.out.println("Duration: " + getDurationHours());
	        System.out.println("Video Conferencing: " + (hasVideoConference ? "Yes" : "No"));
	        System.out.println("Catering: " + (cateringIncluded ? "Included" : "Not Included"));
	        System.out.println("Total Cost: " + calculateCost());
	    }
	}
	 
	// ------------------------------------------------------
//	          MANAGEMENT SYSTEM (CRUD + SEARCH)
	// ------------------------------------------------------
	 
	public class MeetingRoomSystem {
	 
	    List<MeetingRoom> bookings = new ArrayList<>();
	    Scanner sc = new Scanner(System.in);
	 
	    // SEARCH #1 — by roomId (Overloading)
	    public MeetingRoom search(String roomId) {
	        for (MeetingRoom m : bookings)
	            if (m.getRoomId().equalsIgnoreCase(roomId)) return m;
	 
	        return null;
	    }
	 
	    // SEARCH #2 — by organizerName (Overloading)
	    public List<MeetingRoom> search(String organizer, boolean useOrganizer) {
	        List<MeetingRoom> result = new ArrayList<>();
	 
	        for (MeetingRoom m : bookings)
	            if (m.getOrganizerName().equalsIgnoreCase(organizer))
	                result.add(m);
	 
	        return result;
	    }
	 
	    // CREATE
	    public void addBooking() {
	        System.out.print("Room ID: ");
	        String id = sc.next();
	 
	        System.out.print("Organizer: ");
	        String org = sc.next();
	 
	        System.out.print("Date: ");
	        String date = sc.next();
	 
	        System.out.print("Duration Hours: ");
	        int hrs = sc.nextInt();
	 
	        System.out.print("Base Rate: ");
	        double rate = sc.nextDouble();
	 
	        System.out.println("Choose Type: 1.Small 2.Medium 3.Large");
	        int type = sc.nextInt();
	 
	        switch(type) {
	            case 1 -> {
	                System.out.print("Max Capacity: ");
	                int cap = sc.nextInt();
	                bookings.add(new SmallRoom(id, org, date, hrs, rate, cap));
	            }
	            case 2 -> {
	                System.out.print("Has Projector (true/false): ");
	                boolean proj = sc.nextBoolean();
	                bookings.add(new MediumRoom(id, org, date, hrs, rate, proj));
	            }
	            case 3 -> {
	                System.out.print("Video Conference (true/false): ");
	                boolean vc = sc.nextBoolean();
	                System.out.print("Catering Included (true/false): ");
	                boolean cater = sc.nextBoolean();
	                bookings.add(new LargeRoom(id, org, date, hrs, rate, vc, cater));
	            }
	        }
	 
	        System.out.println("Booking Added Successfully!");
	    }
	 
	    // READ
	    public void viewBookings() {
	        if (bookings.isEmpty()) {
	            System.out.println("No bookings available.");
	            return;
	        }
	        for (MeetingRoom m : bookings) {
	            System.out.println("-------------------------");
	            m.displayDetails();
	        }
	    }
	 
	    // UPDATE (simple)
	    public void updateBooking() {
	        System.out.print("Enter Room ID to update: ");
	        String id = sc.next();
	 
	        MeetingRoom m = search(id);
	 
	        if (m == null) {
	            System.out.println("Booking not found!");
	            return;
	        }
	 
	        System.out.print("New Organizer Name: ");
	        m.setOrganizerName(sc.next());
	 
	        System.out.print("New Date: ");
	        m.setBookingDate(sc.next());
	 
	        System.out.println("Updated Successfully!");
	    }
	 
	    // DELETE
	    public void deleteBooking() {
	        System.out.print("Enter Room ID to delete: ");
	        String id = sc.next();
	 
	        MeetingRoom m = search(id);
	        if (m != null) {
	            bookings.remove(m);
	            System.out.println("Deleted Successfully!");
	        } else {
	            System.out.println("Not Found.");
	        }
	    }
	 
	    // MENU
	    public void menu() {
	        int choice;
	        do {
	            System.out.println("\n=== MENU ===");
	            System.out.println("1. Add Booking");
	            System.out.println("2. View All Bookings");
	            System.out.println("3. Search Booking");
	            System.out.println("4. Update Booking");
	            System.out.println("5. Delete Booking");
	            System.out.println("6. Exit");
	 
	            System.out.print("Enter Choice: ");
	            choice = sc.nextInt();
	 
	            switch(choice) {
	                case 1 -> addBooking();
	                case 2 -> viewBookings();
	                case 3 -> {
	                    System.out.println("Search 1.Room ID   2.Organizer");
	                    int c = sc.nextInt();
	                    if (c == 1) {
	                        System.out.print("Room ID: ");
	                        MeetingRoom m = search(sc.next());
	                        if (m != null) m.displayDetails();
	                        else System.out.println("Not Found.");
	                    } else {
	                        System.out.print("Organizer: ");
	                        List<MeetingRoom> res = search(sc.next(), true);
	                        if (res.isEmpty()) System.out.println("No results.");
	                        else res.forEach(MeetingRoom::displayDetails);
	                    }
	                }
	                case 4 -> updateBooking();
	                case 5 -> deleteBooking();
	            }
	 
	        } while (choice != 6);
	    }
	 
	    public static void main(String[] args) {
	        new MeetingRoomSystem().menu();
	    }
	}


