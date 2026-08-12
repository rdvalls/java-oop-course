package org.example;

public class TestCase implements Describable {
    private String name;
    private String priority;

    TestCase(String name, String priority) {
        this.name = name;
        this.priority = priority;
    }

    public String getname() { return name; }
    public String getpriority() { return priority; }

    public void run() {
        System.out.println("Running test: " + name + " priority: " + priority);
    }

    @Override
    public void describe() {
        System.out.println("TestCase: " + name + " | Priority: " + priority);
    }

    @Override
    public String getSummary() {
        return "Test: " + name + " [" + priority + "]";
    }
}