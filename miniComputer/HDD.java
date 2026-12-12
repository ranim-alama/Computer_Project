/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miniComputer;

/**
 *
 * @author User
 */
public class HDD extends Storage {

    private int rpm;
    private final double readSpeed;
    private final double writeSpeed;

    public HDD(int rpm, double readSpeed, double writeSpeed, String deviceName, double totalStg) {
        super(deviceName, totalStg);
        
        this.rpm = rpm;
        this.readSpeed = readSpeed;
        this.writeSpeed = writeSpeed;
    }

    public int getRpm() {
        return rpm;
    }

    public void setRpm(int rpm) {
        this.rpm = rpm;
    }

    public double getReadSpeed() {
        return readSpeed;
    }

    public double getWriteSpeed() {
        return writeSpeed;
    }
    
   
    @Override
    public boolean readData(double amount) {
        if(amount >0&& amount<=getUsedStg())
        {
            
            double time= amount/ readSpeed;
            
            System.out.println("Reading from HDD");
            System.out.println("Reading time: "+ time +"seconds");
            
            return true;
        }
        
        return false;
    }

    @Override
    public boolean writeData(double amount) {
        if (storData(amount)==false)
        {
            return false;
        }
        
        double time= amount / writeSpeed;
        
        System.out.println("Writing data to HDD.. ");
        System.out.println("Writing time: "+time+ "seconds");
        
        return true;
    }

    @Override
    public void displaySpecifications()
    {
        super.displaySpecifications();
        
        System.out.println("Storage Type: HDD");
        System.out.println("Read Speed: "+readSpeed+"MB/s");
        System.out.println("Write Speed " + writeSpeed+"MB/s");
        
    }

}
