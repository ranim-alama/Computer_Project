
package creatcomputer;

import java.util.Scanner;

/**
 *
 * @author Ranim Alama&Dana Ahmaro
 */
public class CreatComputer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       



        Scanner input = new Scanner(System.in);

        // Computer Configuration

        System.out.println("===== Computer Configuration =====");

        System.out.print("Enter computer name: ");
        String compName = input.nextLine();

        while (compName.trim().equals("")) {
            System.out.print("Invalid name. Enter again: ");
            compName = input.nextLine();
        }

        // CPU Configuration

        System.out.println("\n===== CPU Configuration =====");

        System.out.print("Enter CPU model: ");
        String model = input.nextLine();

        while (model.trim().equals("")) {
            System.out.print("Invalid model, Enter again: ");
            model = input.nextLine();
        }

        System.out.print("Enter number of cores: ");
        int cores = input.nextInt();

        while (cores <= 0) {
            System.out.print("Invalid cores. Enter again: ");
            cores = input.nextInt();
        }

        System.out.print("Enter clock speed (GHz): ");
        double clockSpeed = input.nextDouble();

        while (clockSpeed <= 0) {
            System.out.print("Invalid clock speed, Enter again: ");
            clockSpeed = input.nextDouble();
        }

        System.out.print("Enter cache size (KB): ");
        int cacheSizeKB = input.nextInt();

        while (cacheSizeKB < 0) {
            System.out.print("Invalid cache size, Enter again: ");
            cacheSizeKB = input.nextInt();
        }

        input.nextLine();

        System.out.print("Enter CPU architecture: ");
        String architecture = input.nextLine();

        while (architecture.trim().equals("")) {
            System.out.print("Invalid architecture, Enter again: ");
            architecture = input.nextLine();
        }

        CPU cpu = new CPU(model, cores, clockSpeed,
                          cacheSizeKB, architecture);


        // RAM Configuration

        System.out.println("\n===== RAM Configuration =====");

        System.out.print("Enter RAM capacity (MB): ");
        int totalCapacityMB = input.nextInt();

        while (totalCapacityMB <= 0) {
            System.out.print("Invalid capacity. Enter again: ");
            totalCapacityMB = input.nextInt();
        }

        input.nextLine();

        System.out.print("Enter RAM type: ");
        String memoryType = input.nextLine();

        while (memoryType.trim().equals("")) {
            System.out.print("Invalid RAM type. Enter again: ");
            memoryType = input.nextLine();
        }

        System.out.print("Enter RAM speed (MT/s): ");
        int speedMTps = input.nextInt();

        while (speedMTps <= 0) {
            System.out.print("Invalid RAM speed. Enter again: ");
            speedMTps = input.nextInt();
        }

        RAM ram = new RAM(totalCapacityMB, memoryType, speedMTps);

        input.nextLine();


        // Storage Configuration

        System.out.println("\n===== Storage Configuration =====");
        System.out.print("Enter storage device name: ");
        String deviceName = input.nextLine();

        while (deviceName.equals("")) {
            System.out.print("Invalid device name. Enter again: ");
            deviceName = input.nextLine();
        }

        System.out.print("Enter total storage (MB): ");
        double totalStg = input.nextDouble();

        while (totalStg <= 0) {
            System.out.print("Invalid storage capacity. Enter again: ");
            totalStg = input.nextDouble();
        }

        Storage storage = new Storage(deviceName, totalStg);
        // Create Computer

        Computer computer = new Computer(compName, ram, cpu, storage);

        System.out.println("\nComputer created successfully!");


        // Main Menu

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     MiniComputer Simulator");
            System.out.println("================================");
            System.out.println("1. Power On");
            System.out.println("2. Shut Down");
            System.out.println("3. Display Power Status");
            System.out.println("4. Display Computer Specifications");
            System.out.println("5. Display CPU Specifications");
            System.out.println("6. Display RAM Specifications");
            System.out.println("7. Allocate Memory");
            System.out.println("8. Release Memory");
            System.out.println("9. Display Storage Specifications");
            System.out.println("10. Store Data");
            System.out.println("11. Remove Data");
            System.out.println("12. Display CPU Registers");
            System.out.println("13. Reset CPU Registers");
            System.out.println("14. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:

                    computer.powerOn();
                    break;


                case 2:

                    computer.ShutDown();
                    break;


                case 3:

                    computer.getPowerStatus();
                    break;


                case 4:

                    computer.displaySpecifications();
                    break;


                case 5:

                    computer.getCpu().displaySpecifications();
                    break;


                case 6:

                    computer.getRam().displaySpecifications();
                    break;


                case 7:

                    if (computer.isPowerOn()) {

                        System.out.print("Enter memory to allocate (MB): ");
                        

                        if (computer.getRam().allocateMemory(input.nextInt())) {
                            System.out.println("Memory allocated successfully.");
                        } else {
                            System.out.println("Invalid amount or insufficient memory.");
                        }

                    } else {
                        System.out.println("Computer is off.");
                    }

                    break;


                case 8:

                    if (computer.isPowerOn()) {

                        System.out.print("Enter memory to release (MB): ");
                        

                        if (computer.getRam().releaseMemory(input.nextInt())) {
                            System.out.println("Memory released successfully.");
                        } else {
                            System.out.println("Invalid memory amount.");
                        }

                    } else {
                        System.out.println("Computer is off.");
                    }

                    break;


                case 9:

                    computer.getStorage().displaySpecifications();
                    break;


                case 10:

                    if (computer.isPowerOn()) {

                        System.out.print("Enter data size to store (MB): ");
                        

                        if(computer.getStorage().storData(input.nextDouble()))
                            System.out.println("Data stored successfully.");
                        else 
                            System.out.println("Invalid data amount.");

                    } else 
                        System.out.println("Computer is off.");
                    

                    break;


                case 11:

                    if (computer.isPowerOn()) {

                        System.out.print("Enter data size to remove (MB): ");
                        

                        if(computer.getStorage().removeData(input.nextDouble())) 
                            System.out.println("Data removed successfully.");
                        else 
                            System.out.println("Invalid removing.");


                    } else {
                        System.out.println("Computer is off.");
                    }

                    break;


                case 12:

                    System.out.println("Accumulator: "
                            + computer.getCpu().getAccumulator());

                    System.out.println("Program Counter: "
                            + computer.getCpu().getProgramCounter());

                    break;


                case 13:

                    if (computer.isPowerOn()) {

                        computer.getCpu().resetRegisters();
                        System.out.println("Registers reset successfully.");

                    } else {
                        System.out.println("Computer is off.");
                    }

                    break;


                case 14:

                    System.out.println("Goodbye!");
                    break;


                default:

                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 14);

        
    }
}
   
    


    
    

