package org.example;

public class ChromeBrowser extends Browser {
    private String profilePath;

    ChromeBrowser(String name, String version, boolean isHeadless, String profilePath) {
        super(name, version, isHeadless); // completa con los 3 params del padre
        this.profilePath = profilePath;
    }

    @Override
    public void describe() {
        System.out.println("Chrome Browser | " + getname() + " | Profile: " + profilePath + " | Headless: " + getisHeadless());
    }
}

