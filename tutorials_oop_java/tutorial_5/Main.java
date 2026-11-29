
public class Main {
    public static void main(String[] args) {

        WashingMachine wm = new WashingMachine("LG");

        wm.displayBrand();
        wm.turnOn();
        wm.operate();
        wm.turnOff();

        System.out.println();

        Refrigerator fridge = new Refrigerator("Panasonic");

        fridge.displayBrand();
        fridge.turnOn();
        fridge.operate();
        fridge.turnOff();

        System.out.println();

        AirConditioner ac = new AirConditioner("Samsung");

        ac.displayBrand();
        ac.turnOn();
        ac.operate();
        ac.turnOff();

        System.out.println();

        Microwave microwave = new Microwave("Sharp");

        microwave.displayBrand();
        microwave.turnOn();
        microwave.operate();
        microwave.turnOff();
    }
}
