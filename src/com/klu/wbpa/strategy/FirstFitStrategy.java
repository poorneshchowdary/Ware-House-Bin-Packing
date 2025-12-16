package com.klu.wbpa.strategy;

import java.util.List;
import com.klu.wbpa.model.Item;
import com.klu.wbpa.model.Bin;
import com.klu.wbpa.exception.ItemTooLargeException;
import com.klu.wbpa.exception.BinOverFlowException;

public class FirstFitStrategy implements PackingStrategy {

    @Override
    public void pack(List<Item> items, List<Bin> bins) 
            throws ItemTooLargeException {

        for (Item item : items) {          // take one item
            boolean placed = false;

            for (Bin bin : bins) {          // check bins one by one
                try {
                    if (bin.canFit(item)) {
                        bin.addItem(item); // add to first bin that fits
                        placed = true;
                        break;
                    }
                } catch (BinOverFlowException e) {
                    // ignore and try next bin
                }
            }

            if (!placed) {
                throw new ItemTooLargeException(
                    "Item " + item.getItemid() + " cannot fit in any bin"
                );
            }
        }
    }
}
