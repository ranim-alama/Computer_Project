/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miniComputer;

/**
 *
 * @author Dana Ahmaro
 */
public class RAM {

    private final String memoryType;
    private final int totalCapacityMB;
    private int usedMemoryMB;
    private final int speedMTps;

    public RAM(int totalCapacityMB, String memoryType, int speedMTps) {

        this.totalCapacityMB = totalCapacityMB;

        this.memoryType = memoryType;

        this.speedMTps = speedMTps;

        this.usedMemoryMB = 0;
    }

    public int getAvailableMemory() {

        return totalCapacityMB - usedMemoryMB;
    }

    public boolean allocateMemory(int amount) {

        if (amount <= 0 || amount > getAvailableMemory()) {

            return false;
        }

        usedMemoryMB += amount;

        return true;
    }

    public boolean releaseMemory(int amount) {

        if (amount <= 0 || amount > usedMemoryMB) {

            return false;
        }

        usedMemoryMB -= amount;

        return true;
    }

    public double getUsagePercentage() {
        if (totalCapacityMB == 0) {
            return 0.0;
        }

        return (usedMemoryMB * 100.0) / totalCapacityMB;
    }

    public String getMemoryStatus() {
      
        double usage = getUsagePercentage();

        if (usage == 100) {
            return "FULL";
        } else if (usage >= 85) {
            return "CRITICAL";
        } else if (usage >= 60) {
            return "HIGH USAGE";
        } else {
            return "NORMAL";
        }
    }

    public void displaySpecifications() {
        System.out.println("RAM Specifications:");
        System.out.println("Type: " + memoryType);
        System.out.println("Speed: " + speedMTps + " MT/s");
        System.out.println("Total: " + totalCapacityMB + " MB");
        System.out.println("Used: " + usedMemoryMB + " MB");
        System.out.println("Available: " + getAvailableMemory() + " MB");
        System.out.println("Usage: " + getUsagePercentage() + "%");
        System.out.println("Status: " + getMemoryStatus());
    }

    public String getMemoryType() {
        return memoryType;
    }

    public int getTotalCapacityMB() {
        return totalCapacityMB;
    }

    public int getUsedMemoryMB() {
        return usedMemoryMB;
    }

    public int getSpeedMTps() {
        return speedMTps;
    }
    
    
}

