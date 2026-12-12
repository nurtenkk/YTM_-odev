package otel_resepsiyon;

public class StaffKey extends Key{
    public StaffKey(Lock lock) {
        super(lock);
    }

    @Override
    protected boolean canOpen(int room) {
        return true;
    }
}
