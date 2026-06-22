package uz.imaan;

public class Device {
    private String brand;
    private boolean isOn;

    public Device(String brand) {
        this.brand = brand;
        this.isOn = false;
    }
    public void turnOn() {
        isOn = true;
        System.out.println("yoqildi");
    }
    public void turnOff() {
        isOn = false;
        System.out.println("ochirildi");
    }
    public String getBrand() {
        return brand;
    }
    public boolean isOn() {
        return isOn;
    }

}
