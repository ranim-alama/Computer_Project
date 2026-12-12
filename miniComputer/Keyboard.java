/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miniComputer;

/**
 *
 * @author Dana Akram
 */
public class Keyboard implements Connectable {

    private String name;
    private String type;// wire or wireless
    private boolean connected;

    public Keyboard(String name, String type) {
        this.name = name;
        this.type = type;
        this.connected = false;
    }

    public String getType() {
        return type;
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
        System.out.println("Keyboard connected");
        return true;
    }

    @Override
    public boolean disconnect() {
        if (connected == false) {
            return false;
        }
        connected = false;
        System.out.println("Keyboard disconnect");
        return true;

    }

    @Override
    public void displayInfo() {
        System.out.println("Device: Keyboard " + "Name: " + name + " Type: " + type + " Connected: " + connected);
    }

}
