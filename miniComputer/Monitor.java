/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miniComputer;

/**
 *
 * @author Dana Akram
 */
public class Monitor implements Connectable{
    private String name;
    private double screenSize;
    private String resolution;
    private int refreshRate;
    private boolean connected;

    public Monitor(String name, double screenSize, String resolution, int refreshRate, boolean connected) {
        this.name = name;
        this.screenSize = screenSize;
        this.resolution = resolution;
        this.refreshRate = refreshRate;
        this.connected = connected;
    }

    public String getResolution() {
        return resolution;
    }

    

    public double getScreenSize() {
        return screenSize;
    }

    public int getRefreshRate() {
        return refreshRate;
    }
    

    @Override
    public String getName() {
return name;    }

    @Override
    public boolean isConnected() {
return connected;    }

    @Override
    public boolean connect() {
        if (connected == true) {
            return false;
        }
        connected = true;
        System.out.println("Monitor connected");
        return true;
    }

    @Override
    public boolean disconnect() {
        if (connected == false) {
            return false;
        }
        connected = false;
        System.out.println("Monitor disconnect");
        return true;

    }

    @Override
    public void displayInfo() {
        System.out.println("Device: Monitor" + "Name: " + name + " ScreenSize: " + screenSize + " Resolution: " + resolution+" Refresh Rate: "+ refreshRate+ " Connected: "+connected );
    }

    
    
    
    
    
            
}
