package com.pharmacy.app.services;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;
import com.pharmacy.app.models.OrderItem;
import com.pharmacy.app.models.Medicine;
import java.util.*;

@Component
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = org.springframework.context.annotation.ScopedProxyMode.TARGET_CLASS)
public class Cart {
    private Map<Long, OrderItem> items;

    @PostConstruct
    public void init() { items = new LinkedHashMap<>(); }

    public void add(Medicine med, int qty) {
        OrderItem it = items.get(med.getId());
        if (it == null) {
            it = new OrderItem();
            it.setMedicine(med);
            it.setQuantity(qty);
            items.put(med.getId(), it);
        } else {
            it.setQuantity(it.getQuantity() + qty);
        }
    }

    public Collection<OrderItem> getItems() { return items.values(); }

    public int total() {
        return items.values().stream().mapToInt(i -> i.getQuantity() * i.getMedicine().getPrice()).sum();
    }

    public void remove(Long medicineId) { items.remove(medicineId); }

    public void clear() { items.clear(); }
}
