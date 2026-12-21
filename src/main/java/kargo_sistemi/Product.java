package kargo_sistemi;

 record  Product(String name,int price) implements Item
{
    public int price(){
        return price;
    }
}
