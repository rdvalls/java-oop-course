package org.example;

public class Browser {
    private String name;
    private String version;
    private boolean isHeadless;


    Browser(String name, String version, boolean isHeadless) {
        this.name = name;
        this.version = version;
        this.isHeadless = isHeadless;
    }
    // getters

    public String getname () { return name; }
    public String getversion() { return version; }
    public boolean getisHeadless() { return isHeadless; }


    public void describe() {
        System.out.println("Browser " + name + " " + version + " | " + "Headless: " + isHeadless);
    }
}
