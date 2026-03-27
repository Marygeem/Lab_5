public class SmartDevice {
    private String brand;
    private boolean isPowerOn;


    public SmartDevice(String brand, boolean isPowerOn){
        this.brand=brand;
        this.isPowerOn=isPowerOn;
    }

    @Override
    public String toString(){
        return "The brand is "+brand+ (isPowerOn? " ON": " OFF");
    }
}
