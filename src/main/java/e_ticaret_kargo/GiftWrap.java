package e_ticaret_kargo;

public class GiftWrap extends ItemDecorator{
    public GiftWrap(Item item) {
        super(item);
    }

    @Override
    public int price() {
        return super.price()+35;
    }
}
