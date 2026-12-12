package miniComputer;

import java.util.ArrayList;

/**
 *
 * @author Ranim Alama
 */
public class Computer {

    private final String compName;
    private RAM ram;
    private CPU cpu;
    private Storage storage;
    private boolean powerOn;
    private final ArrayList<Connectable> devices;

    public Computer(String compName, RAM ram, CPU cpu, Storage storage) {

        this.compName = compName;
        this.ram = ram;
        this.cpu = cpu;
        this.storage = storage;
        this.powerOn = false;
        this.devices = new ArrayList<>();
    }

    public String getCompName() {
        return compName;
    }

    public RAM getRam() {
        return ram;
    }

    public CPU getCpu() {
        return cpu;
    }

    public Storage getStorage() {
        return storage;
    }

    public void displaySpecifications() {

        System.out.println("Computer name: " + compName);
        cpu.displaySpecifications();
        ram.displaySpecifications();
        storage.displaySpecifications();

        displayConnectedDevices();
    }

    public void powerOn() {
        if (this.powerOn) {
            System.out.println("its on already");
        }
        this.powerOn = true;
    }

    public void ShutDown() {
        if (this.powerOn == false) {
            System.out.println("the computer is off already");
            return;
        }

        ram.releaseMemory(ram.getUsedMemoryMB());
        cpu.resetRegisters();
        this.powerOn = false;

        System.out.println("Computer shutting douw...");
    }

    public void getPowerStatus() {
        if (powerOn) {
            System.out.println("The computer is running");
        } else {
            System.out.println("The computer is off");
        }
    }

    public boolean isPowerOn() {
        return powerOn;
    }

    public boolean upgradeCPU(CPU newCPU) {

        if (powerOn || newCPU == null) {
            return false;
        }

        this.cpu = newCPU;
        return true;
    }

    public boolean upgradeStorage(Storage newStorage) {

        if (powerOn || newStorage == null) {
            return false;
        }
        this.storage = newStorage;
        return true;

    }

    public boolean upgradeRAM(RAM newRAM) {

        if (powerOn || newRAM == null) {
            return false;
        }
        this.ram = newRAM;
        return true;
    }

    public boolean connectDevice(Connectable device) {

        if (device == null) {
            return false;
        }

        if (devices.contains(device)) {
            System.out.println("Device is already connected");
            return true;
        }

        if (device.connect()) {
            devices.add(device);
            return true;

        }
        return false;
    }

    public boolean disconnectDevice(Connectable device) {
        if (device == null) {
            return false;
        }
        if (!devices.contains(device)) {
            System.out.println("It's already disconnected");
            return true;
        }
        if (device.disconnect()) {
            devices.remove(device);
            return true;
        }

        return false;

    }

    public void displayConnectedDevices() {
        System.out.println("Connected I/O devices: ");

        if (devices.isEmpty()) {
            System.out.println("No devices connected");
            return;
        }

        for (Connectable device : devices) {
            device.displayInfo();
        }

    }

    public boolean writeData(double amount) {
        if (!powerOn) {
            System.out.println("The computer is off");
            return false;
        }

        return storage.writeData(amount);
    }

}