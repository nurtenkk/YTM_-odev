package akilli_otopark_sistemi;

public abstract class Acces {
    private final Barier_teknoloji barierTeknoloji;

    public Acces(Barier_teknoloji barierTeknoloji) {
        this.barierTeknoloji = barierTeknoloji;
    }
    public void girisYap() {
        System.out.println(bilgi());
        barierTeknoloji.bariyerAc();
    }
    abstract String bilgi();
}
