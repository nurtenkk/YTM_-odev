package otel_resepsiyon;
public class KeyService {
    public Key createGuestKey(Lock lock, int room) {
        return new GuestKey(lock, room);
    }

    public Key createStaffKey(Lock lock) {
        return new StaffKey(lock);
    }
}
