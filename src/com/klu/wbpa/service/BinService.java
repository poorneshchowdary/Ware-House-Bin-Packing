package com.klu.wbpa.service;

import java.util.List;

import com.klu.wbpa.model.Item;
import com.klu.wbpa.model.Bin;
import com.klu.wbpa.strategy.PackingStrategy;
import com.klu.wbpa.exception.ItemTooLargeException;

public class BinService {

    private List<Item> items;
    private List<Bin> bins;

    public BinService(List<Item> items, List<Bin> bins) {
        this.items = items;
        this.bins = bins;
    }

    public void applyStrategy(PackingStrategy strategy)
            throws ItemTooLargeException {

        strategy.pack(items, bins);
    }

    public List<Item> getItems() {
        return items;
    }

    public List<Bin> getBins() {
        return bins;
    }
}
