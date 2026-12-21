package e_ticaret_kargo;

import java.util.HashMap;
import java.util.Map;

public class CachingShippingProxy implements ShippingService{

    private ShippingService api;
    private Map<String,Integer> cache =new HashMap<>();

    public CachingShippingProxy(ShippingService api) {
        this.api = api;
    }

    @Override
    public int quote(String city) {
       if(cache.containsKey(city)){
        return cache.get(city);
    }
    int price =api.quote(city);
       cache.put(city,price);
       return price;
}}
