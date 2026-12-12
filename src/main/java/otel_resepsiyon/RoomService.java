package otel_resepsiyon;
public class RoomService {
    private int nextRoom = 101;

    public int allocateRoom() {
        return nextRoom++;
    }
}