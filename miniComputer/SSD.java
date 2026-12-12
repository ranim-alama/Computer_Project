
package miniComputer;

/**
 *
 * @author User
 */
public class SSD extends Storage {

    private final double readSpeed;
    private final double writeSpeed;

    public SSD(double readSpeed, double writeSpeed, String deviceName, double totalStg) {
        super(deviceName, totalStg);
        this.readSpeed = readSpeed;
        this.writeSpeed = writeSpeed;
    }

    public double getReadSpeed() {
        return readSpeed;
    }

    public double getWriteSpeed() {
        return writeSpeed;
    }

    @Override
    public boolean writeData(double amount) {
        if (storData(amount)) {

            double time = amount / writeSpeed;

            System.out.println("Writing to SSD");
            System.out.println("Writing time: " + time + "seconds");

            return true;
        }

        return false;
    }

    @Override
    public boolean readData(double amount) {
        if(amount>0&&amount<=getUsedStg())
        {
            double time= amount/readSpeed;
            
            System.out.println("Reading from SSD");
            System.out.println("Reading time: "+time+"seacinds");
            
            return true;
        }
        return false;
    }
    
    @Override
    public void displaySpecifications()
    {
        super.displaySpecifications();
        
        System.out.println("Storage Type: SSD");
        System.out.println("Read Speed: "+readSpeed+"MB/s");
        System.out.println("Write Speed " + writeSpeed+"MB/s");
        
    }
      
}
