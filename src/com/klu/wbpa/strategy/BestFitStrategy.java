package com.klu.wbpa.strategy;

import java.util.List;
import com.klu.wbpa.model.Item;
import com.klu.wbpa.model.Bin;
import com.klu.wbpa.exception.ItemTooLargeException;
import com.klu.wbpa.exception.BinOverFlowException;

public class BestFitStrategy implements PackingStrategy {

    @Override
    public void pack(List<Item> items, List<Bin> bins) 
            throws ItemTooLargeException {

        for (Item item : items) {
            Bin bestBin = null;
            double minSpaceLeft = Double.MAX_VALUE;

            for (Bin bin : bins) {
                if (bin.canFit(item)) {
                    double spaceLeft = bin.getUtilization();
                    if (spaceLeft < minSpaceLeft) {
                        minSpaceLeft = spaceLeft;
                        bestBin = bin;
                    }
                }
            }

            if (bestBin == null) {
                throw new ItemTooLargeException(
                    "Item " + item.getItemid() + " cannot fit in any bin"
                );
            }

            try {
                bestBin.addItem(item);
            } catch (BinOverFlowException e) {
       
            }
        }
    }
}
