package org.example;

public class SmokeTest extends TestCase {

    private String environment;


    SmokeTest(String name, String priority, String environment) {
        super(name, priority);
        this.environment = environment;
    }

    @Override
    public void run() {
        System.out.println("Smoke Test: " + getname() + " | " + "priority: " + getpriority() + " | " + "Environment: " + environment);
    }
}
