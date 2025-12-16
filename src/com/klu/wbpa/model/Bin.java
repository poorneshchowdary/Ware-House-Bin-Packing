package com.klu.wbpa.model;

import java.util.*;
import com.klu.wbpa.exception.BinOverFlowException;

public class Bin {
    private String binId;
    private double capacity;
    private double used = 0.0;
    private List<Item> items = new ArrayList<>();

    public Bin(String binId, double capacity) {
        this.binId = binId;
        this.capacity = capacity;
    }

    public boolean canFit(Item item) {
        return (used + item.getWeight()) <= capacity;
    }

    public void addItem(Item item) throws BinOverFlowException {
        if (!canFit(item)) {
            throw new BinOverFlowException("Bin capacity exceeded!");
        }
        used += item.getWeight();
        items.add(item);
    }

    public double getUtilization() {
        return used / capacity;
    }

    public String getBinId() {
        return binId;
    }

    public List<Item> getItems() {
        return items;
    }
}
