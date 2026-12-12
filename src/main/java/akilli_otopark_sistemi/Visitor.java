package akilli_otopark_sistemi;

public class Visitor  extends Acces{
    public Visitor(Barier_teknoloji barierTeknoloji) {
        super(barierTeknoloji);
    }

    @Override
    String bilgi() {
        return "ziyaterci kartı";
    }
}
