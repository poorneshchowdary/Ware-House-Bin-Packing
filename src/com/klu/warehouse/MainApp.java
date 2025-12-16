package com.klu.warehouse;

import java.util.List;

import com.klu.wbpa.io.ItemReader;
import com.klu.wbpa.io.BinReader;
import com.klu.wbpa.model.Item;
import com.klu.wbpa.model.Bin;
import com.klu.wbpa.strategy.FirstFitStrategy;
import com.klu.wbpa.strategy.PackingStrategy;
import com.klu.wbpa.exception.ItemTooLargeException;

public class MainApp {

    public static void main(String[] args) {

        String itemPath = "data/items.csv";
        String binPath  = "data/bin.csv";

        ItemReader itemReader = new ItemReader();
        BinReader binReader = new BinReader();

        List<Item> items = itemReader.readItems(itemPath);
        System.out.println("Items loaded: " + items.size());

        List<Bin> bins = binReader.readBins(binPath);
        System.out.println("Bins loaded: " + bins.size());

        System.out.println("--------------------------------");

        PackingStrategy strategy = new FirstFitStrategy();
      
        try {
            strategy.pack(items, bins);
            System.out.println("Packing completed successfully.");
        } catch (ItemTooLargeException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("--------------------------------");

        for (Bin bin : bins) {
            System.out.println("Bin " + bin.getBinId() + " contains:");
            for (Item item : bin.getItems()) {
                System.out.println(
                    "   Item " + item.getItemid() +
                    " (Weight: " + item.getWeight() + ")"
                );
            }
        }
    }
}
