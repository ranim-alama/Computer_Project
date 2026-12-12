/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miniComputer;

/**
 *
 * @author Dana Akram
 */
public interface Connectable {
   String getName();
   boolean isConnected();
   boolean connect();
   boolean disconnect();
   void displayInfo();
   
}
