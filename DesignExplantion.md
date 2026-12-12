*author: Ranim Alama and Dana Ahmaro*

MiniComputer Simulator – Phase 2

OOP Design Explanation

In phase 2, we continued working on our phase 1 project and added new features using different OOP concepts.

Inheritance

We used inheritance in the Storage class. We created two classes, HDD and SSD, that extend Storage. Both classes share some attributes and methods, but each one has its own specifications and different reading and writing speeds. This helped us to avoid repeating the same code.

Abstract Class

We made the Storage class abstract because we want to create specific types of storage, not a general storage object. It contains common attributes and methods, also it has abstract methods for reading and writing data. Each subclass implements these methods in its own way.

Interface

We created an interface called Connectable and implemented it in Mouse, Monitor and Printer classes. All these devices can connect and disconnect from the computer, even though they are different types of devices.

Polymorphism and Overriding

In the Computer class, we used a Storage reference that can hold an HDD or SSD object. When we call the read or write method, the method will be executed depending on the actual type of storage.

We also used an ArrayList of Connectable to store different types of devices in the same list and deal with them without needing to know their specific type.

Encapsulation and Has-a Relationship

We used private attributes and public methods to control access to the data. The Computer class has a CPU, RAM, Storage and peripheral devices.

We also added methods to upgrade the hardware, but the computer must be turned off before replacing any internal component.

With this design, we can add more types of storage and devices in the future without changing a lot of our existing code.
شو رايك فيه ك
