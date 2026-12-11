/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package creatcomputer;

/**
 *
 * @author Ranim Alama
 */
public class Computer {
    private final String compName;
    private final RAM ram;
    private final CPU cpu;
    private final Storage storage;
    private boolean powerOn;


    

    public Computer(String compName, RAM ram, CPU cpu, Storage storage) {
        
        this.compName = compName;
        this.ram = ram;
        this.cpu = cpu;
        this.storage = storage;
        this.powerOn = false;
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

    public void displaySpecifications()
    {
       
    System.out.println("Computer name: " + compName);
    cpu.displaySpecifications();
    ram.displaySpecifications();
    storage.displaySpecifications();
    }
        
    public void powerOn()
    {
        if(this.powerOn)
            System.out.println("its on already");
        this.powerOn=true;
    }
    
    public void ShutDown()
    {
        if(this.powerOn==false)
            System.out.println("the computer is off already");
        this.powerOn=false;
    }
     
    public void getPowerStatus()
    {
        if(powerOn)
            System.out.println("The computer is running");
        else 
            System.out.println("The computer is off");
    }  
    
    public boolean isPowerOn() {
        return powerOn;
    }
    
}


