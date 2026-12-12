package otel_resepsiyon;

public abstract class Key {
    private final Lock lock;

    public Key(Lock lock) {
        this.lock = lock;
    }

    public Lock getLock() {
        return lock;
    }
    public final boolean open(int room){
        if(canOpen(room)){
            lock.unlock(room);
            return true;
        }else{
            System.out.println("reddedildi");
            return false;
        }
    }
    protected  abstract boolean canOpen(int room);
}
