package com.ims.set2;
public class Bulb {
    private boolean isOn;
    private boolean isBurned;

    public void turnOn() {
        if (isBurned) {
            isOn = false;
            return;
        }
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public boolean isBurned() {
        return isBurned;
    }

    public void burn() {
        isBurned = true;
        isOn = false;
    }
}