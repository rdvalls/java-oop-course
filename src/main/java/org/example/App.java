package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {

        // ---- Ejercicio 1: Car ----
        Car car1 = new Car("Toyota", "Corolla", 2020);
        car1.describe();
        car1.setYear(-5000);
        car1.setYear(2023);
        car1.describe();

        // ---- Ejercicio 2: Browser ----
        Browser browser1 = new Browser("Chrome", "v110", false);
        browser1.describe();

        // ---- Ejercicio 3: Vehicle + ElectricCar ----
        Vehicle v = new Vehicle("Generic", 2018);
        v.describe();

        ElectricCar tesla = new ElectricCar("Tesla", 2023, 500);
        tesla.describe();

        // ---- Ejercicio 4: ChromeBrowser ---- (lo agregas aquí)
        ChromeBrowser chrome = new ChromeBrowser("Chrome", "v110", false, "C:/users/profile");
        chrome.describe();

        // --- ejercicio 5: Testcase
        TestCase casetest = new TestCase("Login Test ", "High ");
        casetest.run();

        SmokeTest smokes = new SmokeTest("Login Test ", "High ", "Production ");
        smokes.run();


        // ---- Ejercicio 6: Colecciones ----
// LIST
        List<String> browsers = new ArrayList<>();
        browsers.add("Chrome");
        browsers.add("Firefox");
        browsers.add("Safari");

        System.out.println("Total browsers: " + browsers.size());

        for (String browser : browsers) {
            System.out.println("Browser: " + browser);
        }

// MAP
        Map<String, String> testData = new HashMap<>();
        testData.put("username", "roberto");
        testData.put("password", "12345");
        testData.put("environment", "staging");

        System.out.println("\nTest Data:");
        for (Map.Entry<String, String> entry : testData.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        List<TestCase> tests = new ArrayList<>();
        tests.add(new TestCase("Login Test", "High"));
        tests.add(new TestCase("Register  Test", "Medium"));
        tests.add(new TestCase("Checkout  Test", "Low"));

        for (TestCase test : tests) {
            test.run();
        }

        // ---- Ejercicio 8: Interfaces ----
        TestCase tc = new TestCase("Payment Test", "High");
        tc.describe();
        System.out.println(tc.getSummary());

        // ---- Ejercicio 9: Excepciones ----
        List<TestCase> testSuite = new ArrayList<>();
        testSuite.add(new TestCase("Login Test", "High"));
        testSuite.add(new TestCase("Checkout Test", "Medium"));

        try {
            TestCase tcError = testSuite.get(5);
            tcError.run();
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Test not found at that index - " + e.getMessage());
        } finally {
            System.out.println("Test suite execution finished.");
        }

        // ---- Ejercicio 10: Lambdas ----
        List<TestCase> lambdaTests = new ArrayList<>();
        lambdaTests.add(new TestCase("Login Test", "High"));
        lambdaTests.add(new TestCase("Register Test", "Medium"));
        lambdaTests.add(new TestCase("Checkout Test", "Low"));

// Forma tradicional
        System.out.println("--- Traditional ---");
        for (TestCase test : lambdaTests) {
            test.run();
        }

// Forma lambda
        System.out.println("--- Lambda ---");
        lambdaTests.forEach(test -> test.run());

// Lambda con filter - solo tests de prioridad High
        System.out.println("--- Only High Priority ---");
        lambdaTests.stream()
                .filter(test -> test.getpriority().equals("High"))
                .forEach(test -> test.run());



    }
}