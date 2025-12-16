package com.klu.wbpa.template;

import java.io.FileWriter;
import java.util.List;
import com.klu.wbpa.model.Bin;

public class UtillizationReport extends ReportTemplate {

    private List<Bin> bins;
    private StringBuilder report = new StringBuilder();

    public UtillizationReport(List<Bin> bins) {
        this.bins = bins;
    }

    @Override
    protected void gatherData() {
        report.append("binId,utilization\n");
        for (Bin bin : bins) {
            report.append(bin.getBinId())
                  .append(",")
                  .append(bin.getUtilization())
                  .append("\n");
        }
    }

    @Override
    protected void buildReport() {
        // data already formatted
    }

    @Override
    protected void export() {
        try (FileWriter fw = new FileWriter("utilization.csv")) {
            fw.write(report.toString());
        } catch (Exception e) {
            System.out.println("Error writing utilization report");
        }
    }
}
