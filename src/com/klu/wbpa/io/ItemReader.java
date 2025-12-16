package com.klu.wbpa.io;

import java.io.*;
import java.util.*;
import com.klu.wbpa.model.Item;

public class ItemReader{

    public List<Item> readItems(String path) {
        List<Item> items = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                String id = data[0].trim();
                double weight = Double.parseDouble(data[1].trim());

                items.add(new Item(id, weight));
            }
        } 
        catch (FileNotFoundException e) {
            System.out.println("Error: Items CSV file not found! → " + e.getMessage());
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Weight must be a number inside items.csv → " + e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Missing column in items.csv (itemId or weight) → " + e.getMessage());
        }
        catch (IOException e) {
            System.out.println("Error reading items CSV: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Unexpected error while reading items CSV → " + e.getMessage());
        }

        return items;
    }
}

