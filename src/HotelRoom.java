public class HotelRoom {
    // 1 Data Members(Variables)
    private  int roomNumber;
    private String guestName;
    private double pricePerNight;
    private boolean isBooked;

    //2. CONSTRUCTOR (The Initialization Logic)
    public HotelRoom(int roomNumber, double pricePerNight){
        this.roomNumber = roomNumber;

        //Validation logic inside Constructor (Optimization)
        if(pricePerNight > 0){
            this.pricePerNight = pricePerNight;
        } else {
            System.out.println("Error: Price cannot be negative. Setting default 2000.");
            this.pricePerNight = 2000;
        }
        this.isBooked =  false;
        this.guestName = null;
    }

    //3. Methods (Behaviors--Getters and Setters)
    //Read-Only field

    public int getRoomNumber(){
        return  roomNumber;
    }
    public void bookRoom(String guestName){
        if (isBooked){
            System.out.println("Sorry! Room " + roomNumber + " is already booked.");
        }
        else {
            this.guestName = guestName;
            this.isBooked = true;
            System.out.println("Success: Room " + roomNumber + " booked for " + guestName);

        }
    }
    //checkout logic
    public  void checkout(){
        this.guestName = null;
        this.isBooked = false;
        System.out.println("Room " + roomNumber + " is now free.");
    }

    //Helper method to display details..
    public void printRoomDetails(){
        System.out.println("--- Room Details ---");
        System.out.println("Room No: " + roomNumber);
        System.out.println("Price: " + pricePerNight);
        System.out.println("Status: " + (isBooked ? "Occupied by " + guestName : "Available"));
        System.out.println("--------------------");
    }
}
