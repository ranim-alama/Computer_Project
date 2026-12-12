package miniComputer;

import java.util.Scanner;
import java.util.ArrayList;

/**
 * @author Ranim Alama&Dana Ahmaro
 */
public class CreatComputer {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== Computer Configuration =====");
        String compName = readText(input, "Enter computer name: ");

        CPU cpu = createCPU(input);
        RAM ram = createRAM(input);
        Storage storage = createStorage(input);
        Computer computer = new Computer(compName, ram, cpu, storage);

        // Keep references to created devices so they can be selected again.
        ArrayList<Connectable> registeredDevices = new ArrayList<>();
        System.out.println("\nComputer created successfully!");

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
            System.out.println("10. Write Data");
            System.out.println("11. Remove Data");
            System.out.println("12. Display CPU Registers");
            System.out.println("13. Reset CPU Registers");
            System.out.println("14. Read Data");
            System.out.println("15. Upgrade CPU");
            System.out.println("16. Upgrade RAM");
            System.out.println("17. Upgrade Storage");
            System.out.println("18. Connect I/O Device");
            System.out.println("19. Disconnect I/O Device");
            System.out.println("20. Display Connected Devices");
            System.out.println("21. Exit");
            System.out.println("================================");

            choice = readInt(input, "Enter your choice: ", 1, 21);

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
                        int amount = readInt(input, "Enter memory to allocate (MB): ", 1, Integer.MAX_VALUE);
                        if (computer.getRam().allocateMemory(amount)) {
                            System.out.println("Memory allocated successfully.");
                        } else {
                            System.out.println("Insufficient memory.");
                        }
                    } else {
                        System.out.println("Computer is off.");
                    }
                    break;
                case 8:
                    if (computer.isPowerOn()) {
                        int amount = readInt(input, "Enter memory to release (MB): ", 1, Integer.MAX_VALUE);
                        if (computer.getRam().releaseMemory(amount)) {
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
                        double amount = readPositiveDouble(input, "Enter data size to write (MB): ");
                        if (computer.writeData(amount)) {
                            System.out.println("Data written successfully.");
                        } else {
                            System.out.println("Unable to write data.");
                        }
                    } else {
                        System.out.println("Computer is off.");
                    }
                    break;
                case 11:
                    if (computer.isPowerOn()) {
                        double amount = readPositiveDouble(input, "Enter data size to remove (MB): ");
                        if (!computer.getStorage().removeData(amount)) {
                            System.out.println("Unable to remove data.");
                        }
                    } else {
                        System.out.println("Computer is off.");
                    }
                    break;
                case 12:
                    computer.getCpu().displayRegisters();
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
                    if (computer.isPowerOn()) {
                        double amount = readPositiveDouble(input, "Enter data size to read (MB): ");
                        if (computer.getStorage().readData(amount)) {
                            System.out.println("Data read successfully.");
                        } else {
                            System.out.println("Not enough stored data.");
                        }
                    } else {
                        System.out.println("Computer is off.");
                    }
                    break;
                case 15:
                    if (computer.isPowerOn()) {
                        System.out.println("Shut down the computer before upgrading.");
                    } else if (computer.upgradeCPU(createCPU(input))) {
                        System.out.println("CPU upgraded successfully.");
                    }
                    break;
                case 16:
                    if (computer.isPowerOn()) {
                        System.out.println("Shut down the computer before upgrading.");
                    } else if (computer.upgradeRAM(createRAM(input))) {
                        System.out.println("RAM upgraded successfully.");
                    }
                    break;
                case 17:
                    if (computer.isPowerOn()) {
                        System.out.println("Shut down the computer before upgrading.");
                    } else if (computer.upgradeStorage(createStorage(input))) {
                        System.out.println("Storage replaced successfully. No data was transferred.");
                    }
                    break;
                case 18:
                    System.out.println("1. Connect a new device");
                    System.out.println("2. Reconnect an existing device");
                    int connectChoice = readInt(input, "Enter choice: ", 1, 2);
                    if (connectChoice == 1) {
                        Connectable device = createDevice(input);
                        if (computer.connectDevice(device)) {
                            registeredDevices.add(device);
                        } else {
                            System.out.println("Unable to connect device.");
                        }
                    } else {
                        Connectable device = selectDevice(input, registeredDevices);
                        if (device != null && !computer.connectDevice(device)) {
                            System.out.println("Unable to connect device.");
                        }
                    }
                    break;
                case 19:
                    Connectable device = selectDevice(input, registeredDevices);
                    if (device != null && !computer.disconnectDevice(device)) {
                        System.out.println("Unable to disconnect device.");
                    }
                    break;
                case 20:
                    computer.displayConnectedDevices();
                    break;
                case 21:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 21);

        input.close();
    }

    public static CPU createCPU(Scanner input) {
        System.out.println("\n===== CPU Configuration =====");
        String model = readText(input, "Enter CPU model: ");
        int cores = readInt(input, "Enter number of cores: ", 1, Integer.MAX_VALUE);
        double clockSpeed = readPositiveDouble(input, "Enter clock speed (GHz): ");
        int cacheSizeKB = readInt(input, "Enter cache size (KB): ", 0, Integer.MAX_VALUE);
        String architecture = readText(input, "Enter CPU architecture: ");
        return new CPU(model, cores, clockSpeed, cacheSizeKB, architecture);
    }

    public static RAM createRAM(Scanner input) {
        System.out.println("\n===== RAM Configuration =====");
        int totalCapacityMB = readInt(input, "Enter RAM capacity (MB): ", 1, Integer.MAX_VALUE);
        String memoryType = readText(input, "Enter RAM type: ");
        int speedMTps = readInt(input, "Enter RAM speed (MT/s): ", 1, Integer.MAX_VALUE);
        return new RAM(totalCapacityMB, memoryType, speedMTps);
    }

    public static Storage createStorage(Scanner input) {
        System.out.println("\n===== Storage Configuration =====");
        System.out.println("1. SSD");
        System.out.println("2. HDD");
        int storageType = readInt(input, "Choose storage type: ", 1, 2);
        String deviceName = readText(input, "Enter storage device name: ");
        double totalStg = readPositiveDouble(input, "Enter total storage (MB): ");
        double readSpeed = readPositiveDouble(input, "Enter read speed (MB/s): ");
        double writeSpeed = readPositiveDouble(input, "Enter write speed (MB/s): ");

        if (storageType == 1) {
            return new SSD(readSpeed, writeSpeed, deviceName, totalStg);
        } else {
            int rpm = readInt(input, "Enter RPM: ", 1, Integer.MAX_VALUE);
            return new HDD(rpm, readSpeed, writeSpeed, deviceName, totalStg);
        }
    }

    public static Connectable createDevice(Scanner input) {
        System.out.println("\n===== I/O Device Configuration =====");
        System.out.println("1. Mouse");
        System.out.println("2. Monitor");
        System.out.println("3. Printer");
        int type = readInt(input, "Choose device type: ", 1, 3);
        String name = readText(input, "Enter device name: ");

        if (type == 1) {
            System.out.println("1. Wired");
            System.out.println("2. Wireless");
            int mouseType = readInt(input, "Choose connection type: ", 1, 2);
            String connectionType = mouseType == 1 ? "Wired" : "Wireless";
            int dpi = readInt(input, "Enter DPI: ", 1, Integer.MAX_VALUE);
            return new Mouse(name, connectionType, dpi);
        } else if (type == 2) {
            double screenSize = readPositiveDouble(input, "Enter screen size (inches): ");
            String resolution = readText(input, "Enter resolution: ");
            int refreshRate = readInt(input, "Enter refresh rate (Hz): ", 1, Integer.MAX_VALUE);
            // Use the constructor in the uploaded Monitor class.
            return new Monitor(name, screenSize, resolution, refreshRate, false);
        } else {
            System.out.println("1. Color printer");
            System.out.println("2. Black and white printer");
            int color = readInt(input, "Choose printer type: ", 1, 2);
            return new Printer(name, color == 1);
        }
    }

    public static Connectable selectDevice(Scanner input, ArrayList<Connectable> registeredDevices) {
        if (registeredDevices.isEmpty()) {
            System.out.println("No registered devices.");
            return null;
        }
        System.out.println("0. Cancel");
        for (int i = 0; i < registeredDevices.size(); i++) {
            Connectable device = registeredDevices.get(i);
            String status = device.isConnected() ? "Connected" : "Disconnected";
            System.out.println((i + 1) + ". " + device.getName() + " (" + status + ")");
        }
        int index = readInt(input, "Select device: ", 0, registeredDevices.size());
        if (index == 0) {
            return null;
        }
        return registeredDevices.get(index - 1);
    }

    // Input validation helpers. All input uses nextLine to avoid skipped lines.
    public static String readText(Scanner input, String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Invalid text. Try again.");
        }
    }

    public static int readInt(Scanner input, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(input.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // Invalid integer: ask again.
            }
            System.out.println("Invalid integer. Try again.");
        }
    }

    public static double readPositiveDouble(Scanner input, String message) {
        while (true) {
            System.out.print(message);
            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (Double.isFinite(value) && value > 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // Invalid number: ask again.
            }
            System.out.println("Enter a positive number.");
        }
    }
}
