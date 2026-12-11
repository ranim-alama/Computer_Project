/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package creatcomputer;

/**
 *
 * @author Ranim Alama
 */
public class Storage {
    private final String deviceName;
    private double usedStg;
    private final double totalStg;
   

    public Storage(String deviceName, double totalStg) {
        
        this.deviceName = deviceName;
        usedStg =0;
        this.totalStg = totalStg;
       
    }

    public String getDeviceName() {
        return deviceName;
    }

    public double getUsedStg() {
        return usedStg;
    }

    public double getTotalStg() {
        return totalStg;
    }
    
    public double getAvalibleStg()
    {
        return totalStg-usedStg;
    }
    
    public boolean storData(double amountData)
    {
        if(amountData > getAvalibleStg())
        {
            System.out.println("Can't store, Storge is full); ");
            return false;
        }
        else if(amountData<=0)
        {
            System.out.println("can't store negative capacity ");
            return false;
        }
        else
        {
            usedStg+=amountData;
            System.out.println("saved");
        }
        return true;
    }
    
    public boolean removeData(double amountData)
    {
        
        if(amountData<=0)
        {
            System.out.println("can't remove negative ");
            return false;
        }
        else if (usedStg<amountData)
        {
            System.out.println("the sorge is already empty");
            return false;
        }
        else
        {
            usedStg-=amountData;
            System.out.println("removed");
        }
        return true;
    }
    
    public void displaySpecifications()
    {
        System.out.println("Device name : "+deviceName);
        System.out.println("Total Storage : "+totalStg+"MB");
        System.out.println("Used Storage : "+usedStg+"MB");
        System.out.println("Avalabile Storage : "+getAvalibleStg()+"MB");
    }
    
    public boolean clear()
    {
        usedStg=0;
        return true;
    }
    public double getUsagePercentage() {
        if (totalStg == 0) {
            return 0.0;
        }

        return (usedStg * 100.0) / totalStg;
    }
}



