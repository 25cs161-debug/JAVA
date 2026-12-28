package day16;

public class Hasarelationcomposition {
    public static void main(String[] args) {
        House h = new House();
        h.displayHouse();
    }
    
} //this is strong method because one class depends upon another class
class Room{
    void display(){
        System.out.println("Room is available");
    }
}
class House{
    private Room room;
    House(){
        room = new Room();

    }
    void displayHouse(){
        room.display();
        System.out.println("House Details");
    }
}