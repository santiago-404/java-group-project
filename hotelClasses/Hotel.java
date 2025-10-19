package hotelClasses;
import java.util.*;

public class Hotel {
  private ArrayList <Floors> floors;

  public Hotel(int numberOfFloors, int roomsPerFloor){
    floors = new ArrayList<>();
    for(int i = 1; i <= numberOfFloors; i++){
      floors.add(new Floors(i, roomsPerFloor));
    }
  }

  public String getFloorAndRoomList(){
    String floorAndRoomList = "";
    for (Floors floor : floors) {
      floorAndRoomList += floor.getRooms() + "\n";
    }
    return floorAndRoomList;
  }
    
  // public Rooms findRoom(){
  //   for (Floors floor : floors) {
  //     List<Rooms> = floor.getRooms();
  //   }
  // }
}
