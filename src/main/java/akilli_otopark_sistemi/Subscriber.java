package akilli_otopark_sistemi;

public class Subscriber extends Acces{

    public Subscriber(Barier_teknoloji barierTeknoloji) {
        super(barierTeknoloji);
    }

    @Override
    String bilgi() {

        return "abone kartı:";
    }
}
