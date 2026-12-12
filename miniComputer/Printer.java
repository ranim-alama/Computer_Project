/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miniComputer;

/**
 *
 * @author User
 */

    
 
public class Printer implements Connectable {

    private String name;
    private boolean colorPrinter;
    private boolean connected;

    public Printer(String name, boolean colorPrinter) {
        this.name = name;
        this.colorPrinter = colorPrinter;
        this.connected = false;
    }

    
    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    @Override
    public boolean connect() {
        if (connected == true) {
            return false;
        }
        connected = true;
        System.out.println("Printer connected");
        return true;
    }

    @Override
    public boolean disconnect() {
        if (connected == false) {
            return false;
        }
        connected = false;
        System.out.println("Printer disconnect");
        return true;

    }

    public boolean isColorPrinter() {
        return colorPrinter;
    }

    @Override
    public void displayInfo() {
        System.out.println("Device: Printer " + "Name: " + name + " ColorPtinter: " + colorPrinter + " Connected: " + connected);
    }

}

    

