import java.util.*;
import hotelClasses.*;

public class HotelSystem {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    Hotel myHotel = new Hotel(2, 3);
    System.out.println(myHotel.getFloorAndRoomList());

    while(true){
      System.out.println("=== HOTEL SYSTEM ===");
      System.out.println("1. View Rooms");
      System.out.println("2. Book Room");
      System.out.println("3. Exit");
      System.out.print("Enter choice: ");

      int choice = scanner.nextInt();

      switch (choice) {
        case 1:
          System.out.println("should go to view rooms");
          break;
        case 2:
          System.out.println("Should go to booking phase");
          break;
        case 3:
          System.out.println("Goodbye!");
          break;
      }
    }
      
  }
  
}