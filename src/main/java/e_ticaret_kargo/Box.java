package e_ticaret_kargo;

import java.util.ArrayList;
import java.util.List;

public class Box implements Item{

    private String name;
    List<Item> BoxItems= new ArrayList<>();

    public Box(String name) {
        this.name = name;
    }

    public Box add(Item item){
        BoxItems.add(item);
        return this;
    }
    @Override
    public String name() {
        return name;
    }

    @Override
    public int price() {
        return BoxItems.stream()
                .mapToInt(Item::price)
                .sum();

    }

    @Override
    public void print(String indent) {
        System.out.println(indent+"+"+name + "+"+price());
        for(Item ıtem : BoxItems){
            ıtem.print(indent + " ");
        }

    }
}
