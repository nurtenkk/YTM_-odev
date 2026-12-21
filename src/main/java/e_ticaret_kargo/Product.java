package e_ticaret_kargo;

record  Product(String name,int price) implements Item {

    @Override
    public void print(String indent) {
        System.out.println("ad: "+name+" fiyatı: "+price);
    }
}
