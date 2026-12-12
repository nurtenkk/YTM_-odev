package otel_resepsiyon;

public class CardLock implements Lock{
    @Override
    public void unlock(int room) {
        System.out.println("kart oda "+ room+"açıldı");
    }
}
