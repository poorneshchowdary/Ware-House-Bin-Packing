package com.klu.wbpa.template;

import java.io.FileWriter;
import java.util.List;
import com.klu.wbpa.model.Bin;
import com.klu.wbpa.model.Item;

public class PackingPlanReport extends ReportTemplate {

    private List<Bin> bins;
    private StringBuilder report = new StringBuilder();

    public PackingPlanReport(List<Bin> bins) {
        this.bins = bins;
    }

    @Override
    protected void gatherData() {
        for (Bin bin : bins) {
            report.append("Bin ").append(bin.getBinId()).append(":\n");
            for (Item item : bin.getItems()) {
                report.append("  - Item ")
                      .append(item.getItemid())
                      .append("\n");
            }
        }
    }

    @Override
    protected void buildReport() {
        // already built using StringBuilder
    }

    @Override
    protected void export() {
        try (FileWriter fw = new FileWriter("packing_plan.txt")) {
            fw.write(report.toString());
        } catch (Exception e) {
            System.out.println("Error writing packing plan");
        }
    }
}
