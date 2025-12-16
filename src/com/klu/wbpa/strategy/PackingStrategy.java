package com.klu.wbpa.strategy;

import java.util.List;
import com.klu.wbpa.model.Item;
import com.klu.wbpa.model.Bin;
import com.klu.wbpa.exception.ItemTooLargeException;

public interface PackingStrategy {

    void pack(List<Item> items, List<Bin> bins) 
            throws ItemTooLargeException;
}
