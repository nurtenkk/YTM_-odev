package kargo_sistemi;

import java.util.ArrayList;
import java.util.List;

public class Box implements Item{

    private final List<Item> items=new ArrayList<>();

    public Box add(Item item){
        items.add(item);
        return this;
    }
    @Override
    public int price() {
        int total=0;
        for(Item item:items){
            total+=item.price();
        }
        return total;
    }
}
