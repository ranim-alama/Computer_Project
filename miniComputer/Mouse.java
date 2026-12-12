/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miniComputer;

/**
 *
 * @author Dana Akram
 */
public class Mouse implements Connectable {

    private String name;
    private String type;// wire or wireless
    private int dpi;//Mouse Sensitivity
    private boolean connected;

    public Mouse(String name, String type, int dpi) {
        this.name = name;
        this.type = type;
        this.dpi = dpi;
        this.connected = false;
    }

    public String getType() {
        return type;
    }

    public int getDpi() {
        return dpi;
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
        System.out.println("Mouse connected");
        return true;
    }

    @Override
    public boolean disconnect() {
        if (connected == false) {
            return false;
        }
        connected = false;
        System.out.println("Mouse disconnect");
        return true;

    }

    @Override
    public void displayInfo() {
        System.out.println("Device: Mouse " + "Name: " + name + " Type: " + type +" DPI "+ dpi + "Connected: " + connected);
    }

}
