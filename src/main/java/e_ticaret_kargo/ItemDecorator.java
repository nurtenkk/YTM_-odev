package e_ticaret_kargo;

public class ItemDecorator implements Item{
    private final Item item;

    public ItemDecorator(Item item) {
        this.item = item;
    }
    @Override
    public String name() {
        return item.name();
    }

    @Override
    public int price() {
        return item.price();
    }

    @Override
    public void print(String indent) {
        item.print(indent);
    }
}
