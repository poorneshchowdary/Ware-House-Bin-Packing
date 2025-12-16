package com.klu.wbpa.io;

import java.io.*;
import java.util.*;
import com.klu.wbpa.model.Bin;

public class BinReader {

    public List<Bin> readBins(String path) {
        List<Bin> bins = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;
            br.readLine(); // skip header (binId,capacity)

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                String id = data[0].trim();
                double capacity = Double.parseDouble(data[1].trim());

                bins.add(new Bin(id, capacity));
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: Bins CSV file not found! → " + e.getMessage());
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Capacity must be a number inside bins.csv → " + e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Missing column in bins.csv (binId or capacity) → " + e.getMessage());
        }
        catch (IOException e) {
            System.out.println("Error reading bins CSV: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Unexpected error while reading bins CSV → " + e.getMessage());
        }

        return bins;
    }
}
