package kargo_sistemi;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class CachingShippingProxy implements ShippingService{
    private final ShippingService service;
    private final Map<String,Integer> cache = new HashMap<>();

    public CachingShippingProxy(ShippingService service) {
        this.service = service;
    }

    @Override
    public int quote(String city) {
        String key=city.toLowerCase(Locale.ROOT);
        if (cache.containsKey(key)){
            System.out.println("Cacheden döndürüldü "+ city);}
        return cache.get(key);

    }


}
