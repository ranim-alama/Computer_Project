/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miniComputer;

/**
 *
 * @author Dana Akram
 */
public class CPU {

    private final String model;
    private final int cores;
    private final double clockSpeed;
    private int accumulator;
    private final int cacheSizeKB;
    private int programCounter;
    private final String architecture;

    public CPU(String model, int cores, double clockSpeed,
            int cacheSizeKB, String architecture) {

        this.model = model;
        this.cores = cores;
        this.clockSpeed = clockSpeed;
        this.cacheSizeKB = cacheSizeKB;
        this.architecture = architecture;

        this.accumulator = 0;
        this.programCounter = 0;
    }

    public void displaySpecifications() {

        System.out.println("Model : " + model);
        System.out.println("Number of Cores : " + cores);
        System.out.println("Architecture : " + architecture);
        System.out.println("Clock Speed : " + clockSpeed + " GHz");
        System.out.println("Cache Size : " + cacheSizeKB + "KB");

    }

    public void resetRegisters() {

        accumulator = 0;
        programCounter = 0;

    }

    public String getModel() {
        return model;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public int getCacheSizeKB() {
        return cacheSizeKB;
    }

    public String getArchitecture() {
        return architecture;
    }

    public void displayRegisters() {
        System.out.println("Accumulator: " + accumulator);
        System.out.println("Program Counter: " + programCounter);
    }

}
