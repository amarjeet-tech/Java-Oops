//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1. Creating Objects (Heap Memory allocation)
        //'room1' Stack memory so object in Heap
        HotelRoom room1 = new HotelRoom(101, 5000);
        HotelRoom room2 =  new HotelRoom(102, -100);// Testing validation logic

        //2. Testing Data Logic
        room1.printRoomDetails();

        // No Direct access allowed
        //room1.pricePerNight =  500; // ERROR found because variable is private

        //3. Business Logic Execution
        room1.bookRoom("Amit Sharma"); // Valid booking
        room1.printRoomDetails();

        room1.bookRoom("Rahul"); // Failed because already booked

        //4. checking validation
        System.out.println("Checking Room 2 (Negative Price Handling):");
        room2.printRoomDetails();

        }
}