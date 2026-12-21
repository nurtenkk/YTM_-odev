package e_ticaret_kargo;

public class Insurance extends ItemDecorator{
    public Insurance(Item item) {
        super(item);
    }

    @Override
    public int price() {
        return super.price()*110/100;
    }
}
