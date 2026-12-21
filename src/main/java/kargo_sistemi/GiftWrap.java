package kargo_sistemi;

record GiftWrap(Item inner)implements Item {
    @Override
    public int price() {
        return (int) Math.round(inner.price()*1.10);
    }
}
