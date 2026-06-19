package com.ims.set2;

import android.util.Log;

public class LampTestRunner {
    private static final String TAG = "LampTests";
    private static StringBuilder report;

    public static String runTests() {
        report = new StringBuilder();

        addTitle("Lamp and Bulb Test Report");

        testLampStartsOff();
        testTurnOn();
        testTurnOff();
        testBrighten();
        testDimToZero();
        testBurnBulb();
        testBurnedBulbCannotShine();
        testReplaceBulbOnlyWhenOff();

        return report.toString();
    }

    private static void addTitle(String title) {
        report.append(title).append("\n");
        report.append("========================\n\n");
    }

    private static void assertTest(String testName, boolean condition) {
        String result;

        if (condition) {
            result = "PASS: " + testName;
            Log.d(TAG, result);
        } else {
            result = "FAIL: " + testName;
            Log.e(TAG, result);
        }

        report.append(result).append("\n");
    }

    private static void testLampStartsOff() {
        report.append("\n[Initial State]\n");

        Lamp lamp = new Lamp();

        assertTest("Lamp starts off", !lamp.isOn());
        assertTest("Initial intensity is 0", lamp.getIntensity() == 0);
        assertTest("Lamp is not shining initially", !lamp.isShining());
    }

    private static void testTurnOn() {
        report.append("\n[Turn On]\n");

        Lamp lamp = new Lamp();

        lamp.turnOn();

        assertTest("Lamp turns on", lamp.isOn());
        assertTest("Intensity becomes 1 when turned on", lamp.getIntensity() == 1);
        assertTest("Lamp shines when on", lamp.isShining());
    }

    private static void testTurnOff() {
        report.append("\n[Turn Off]\n");

        Lamp lamp = new Lamp();

        lamp.turnOn();
        lamp.turnOff();

        assertTest("Lamp turns off", !lamp.isOn());
        assertTest("Intensity becomes 0 after turnOff", lamp.getIntensity() == 0);
        assertTest("Lamp does not shine after turnOff", !lamp.isShining());
    }

    private static void testBrighten() {
        report.append("\n[Brighten]\n");

        Lamp lamp = new Lamp();

        lamp.turnOn();
        lamp.brighten();

        assertTest("Brighten increases intensity", lamp.getIntensity() == 2);
        assertTest("Lamp still shines after brighten", lamp.isShining());
    }

    private static void testDimToZero() {
        report.append("\n[Dim]\n");

        Lamp lamp = new Lamp();

        lamp.turnOn();
        lamp.dim();

        assertTest("Dim to 0 turns lamp off", !lamp.isOn());
        assertTest("Dim to 0 sets intensity 0", lamp.getIntensity() == 0);
        assertTest("Dim to 0 stops shining", !lamp.isShining());
    }

    private static void testBurnBulb() {
        report.append("\n[Burn Bulb]\n");

        Lamp lamp = new Lamp();

        lamp.turnOn();

        for (int i = 0; i < 10; i++) {
            lamp.brighten();
        }

        assertTest("Bulb burns when intensity exceeds 10", lamp.isBulbBurned());
        assertTest("Lamp turns off after bulb burns", !lamp.isOn());
        assertTest("Intensity becomes 0 after bulb burns", lamp.getIntensity() == 0);
        assertTest("Burned bulb does not shine", !lamp.isShining());
    }

    private static void testBurnedBulbCannotShine() {
        report.append("\n[Burned Bulb Cannot Shine]\n");

        Lamp lamp = new Lamp();

        lamp.turnOn();

        for (int i = 0; i < 10; i++) {
            lamp.brighten();
        }

        lamp.turnOn();

        assertTest("Burned bulb cannot turn lamp on", !lamp.isOn());
        assertTest("Burned bulb cannot shine", !lamp.isShining());
    }

    private static void testReplaceBulbOnlyWhenOff() {
        report.append("\n[Replace Bulb]\n");

        Lamp lamp = new Lamp();

        lamp.turnOn();

        boolean replaceWhileOn = lamp.replaceBulb();

        assertTest("Cannot replace bulb while lamp is on", !replaceWhileOn);

        lamp.turnOff();

        boolean replaceWhileOff = lamp.replaceBulb();

        assertTest("Can replace bulb while lamp is off", replaceWhileOff);
        assertTest("New bulb is not burned", !lamp.isBulbBurned());
    }
}