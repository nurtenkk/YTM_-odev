package otel_resepsiyon;

public class GuestKey extends Key{
    private final int assignedRoom;

    public GuestKey(Lock lock, int assignedRoom) {
        super(lock);
        this.assignedRoom = assignedRoom;
    }

    @Override
    protected boolean canOpen(int room) {
        return this.assignedRoom==room;
    }

    public int getAssignedRoom() {
        return assignedRoom;
    }
}
