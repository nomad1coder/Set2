package  com.ims.set2;

public class Lamp {
    private boolean isOn;
    private int intensity;
    private Bulb bulb;

    public Lamp() {
        this.isOn = false;
        this.intensity = 0;
        this.bulb = new Bulb();
    }

    public void turnOn() {
        if (bulb.isBurned()) {
            isOn = false;
            intensity = 0;
            bulb.turnOff();
            return;
        }

        isOn = true;

        if (intensity == 0) {
            intensity = 1;
        }

        bulb.turnOn();
    }

    public void turnOff() {
        isOn = false;
        intensity = 0;
        bulb.turnOff();
    }

    public void brighten() {
        if (!isOn) {
            return;
        }

        if (intensity + 1 > 10) {
            bulb.burn();
            turnOff();
            return;
        }

        intensity++;
    }

    public void dim() {
        if (!isOn) {
            return;
        }

        intensity--;

        if (intensity <= 0) {
            turnOff();
        }
    }

    public boolean replaceBulb() {
        if (isOn) {
            return false;
        }

        bulb = new Bulb();
        return true;
    }

    public boolean isOn() {
        return isOn;
    }

    public boolean isShining() {
        return isOn && intensity > 0 && bulb.isOn();
    }

    public boolean isBulbBurned() {
        return bulb.isBurned();
    }

    public int getIntensity() {
        return intensity;
    }
}