package com.chpz.furnis.entity;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Set;

public class Cart {
    //包含多个CartItem的购物车
    private HashMap<Integer, CartItem> items = new HashMap<>();
    private Integer totalCount = 0;

    public HashMap<Integer, CartItem> getItems() {
        return items;
    }

    public BigDecimal getCartTotalPrice() {
        BigDecimal cartTotalPrice = new BigDecimal("0");
        Set<Integer> keyedSet = items.keySet();
        for (Integer key : keyedSet) {
            CartItem cartItem = items.get(key);
            cartTotalPrice = cartTotalPrice.add(cartItem.getTotalPrice());
        }
        return cartTotalPrice;
    }

    public Integer getTotalCount() {
        totalCount = 0;
        Set<Integer> keys = items.keySet();
        for (Integer id : keys) {
//            CartItem item = items.get(id);
//            totalCount =  totalCount + item.getCount();
            totalCount += items.get(id).getCount();
        }

        return totalCount;
    }

    //添加家居到cart
    public void addItem(CartItem cartItem) {
        CartItem item = items.get(cartItem.getId());
        if (null == item) {
            items.put(cartItem.getId(), cartItem);
        } else {
            item.setCount(item.getCount() + 1);
            item.setTotalPrice(item.getTotalPrice().add(cartItem.getPrice()));
        }
    }

    public void updateItem(int id, int count) {
        CartItem cartItem = items.get(id);
        if (null != cartItem) {
            cartItem.setCount(count);
            cartItem.setTotalPrice(cartItem.getPrice().multiply(new BigDecimal(cartItem.getCount())));

        }
    }

    public void delItem(int id) {
        CartItem cartItem = items.get(id);
        if (null != cartItem) {
            cartItem.setCount(0);
        }
        items.remove(id);
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.size() == 0;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "items=" + items +
                '}';
    }
}
