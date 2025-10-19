package hotelClasses;

public class Rooms {
  private int roomNumber;
  private boolean isBooked;

  public Rooms(int roomNumber){
    this.roomNumber = roomNumber; 
    this.isBooked = false;
  }

  public int getRoomNumber(){
    return this.roomNumber;
  }

  public Boolean isBooked(){
    return this.isBooked;
  }

  public void book(){
    isBooked = true;
  }

  public void release(){
    isBooked = false;
  }

  @Override
  public String toString(){
    return "Room: " + this.roomNumber + " Booked: " + isBooked();
  }
  
}