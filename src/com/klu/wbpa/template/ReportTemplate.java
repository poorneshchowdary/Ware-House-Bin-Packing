package com.klu.wbpa.template;

public abstract class ReportTemplate {

    public final void generate() {
        gatherData();
        buildReport();
        export();
    }

    protected abstract void gatherData();
    protected abstract void buildReport();
    protected abstract void export();
}
