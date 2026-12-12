package otel_resepsiyon;

public class MobileLock implements Lock{
    @Override
    public void unlock(int room) {
        System.out.println("mobil oda "+ room+"açıldı");
    }
}
