package hotelClasses;
import java.util.*;

public class Floors {
  private int floorNumber;
  private ArrayList <Rooms> rooms;

  public Floors(int floorNumber, int roomsPerFloor){
    this.floorNumber = floorNumber;

    rooms = new ArrayList<>();
    for(int i = 1; i <= roomsPerFloor; i++){
      //to get 100 => 101 room numbers instead of starting at 101
      rooms.add(new Rooms(floorNumber * 100 + (i - 1)));
    }
  }

  public int getFloorNumber(){
    return this.floorNumber;
  }

  //test
  //room is the toString of a room Object
  public String getRooms(){
    String floorRooms = "";
    for (Rooms room : rooms) {
      floorRooms += room + "\n";
    }
    return floorRooms;
  }

  @Override
  public String toString(){
    return "Floor: " + getFloorNumber();
  }
}
