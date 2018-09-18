package com.qualys.nac.config;

public class GraphiteMetric {

    private String className;
    private String name;

    public GraphiteMetric(String className, String name) {
        this.className = className;
        this.name = name;
    }

    public String getClassName() {
        return className;
    }

    public String getName() {
        return name;
    }
}
