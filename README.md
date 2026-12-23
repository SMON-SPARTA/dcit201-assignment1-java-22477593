# DCIT 201 Assignment 1 (Java)

- **Name:** Agyemang Tweneboah Simon
- **Student ID:** 22477593
- **Repository:** https://github.com/\<username\>/dcit201-assignment1-java-22477593

## Question 1: Encapsulation

Run:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```text
Deposit 8000: true
Deposit -50: false
Withdraw, wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to self: false
Transfer to null: false
Kofi withdraws 1000 (over balance): false
Ama withdraws 4500 (over daily limit): false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Old PIN after change: false
New PIN after change: true
Caught: Phone number must be 10 digits starting with 0
Ama's transactions: 4
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```

### In your README

**Why is there no setBalance() and no getPin()?**

There is no `setBalance()` because the balance should not be modified directly by external classes. It should only be changed through controlled methods such as `deposit()`, `withdraw()` and `transfer()`. These methods enforce validation rules and prevent unauthorised or invalid transactions.

There is no `getPin()` because exposing the PIN would create a security risk. The PIN is kept private and checked internally whenever authentication is required.

**What could go wrong if balance were public?**

If the balance were public, any class could directly modify it without following the wallet's validation rules. For example, another class could change the balance to a negative amount or increase it without making a deposit. This would compromise data integrity and security. Keeping the balance private protects it from unauthorised access and modification.

---

## Question 2: Inheritance

Run:

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GE-1357-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### In your README

**Class hierarchy**

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Compiler error when overriding getRegistrationNumber() in Taxi**

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

**Explanation**

The compiler error occurs because `getRegistrationNumber()` is declared as a `final` method in the `Vehicle` superclass. In Java, a final method cannot be overridden by a subclass.

Therefore, the `Taxi` class cannot provide its own implementation of this method. This restriction ensures that the original implementation in the parent class remains unchanged in all subclasses.

---

## Question 3: Polymorphism

Run:

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```text
E001 | Esi Owusu | Salaried | GHS 4500.00
E002 | Yaw Darko | Hourly | GHS 3500.00
E003 | Akua Sarpong | Commission | GHS 2750.00
E004 | Kwame Asante | Intern | GHS 1200.00
Total payroll: GHS 11950.00
Bonus (10%): GHS 450.00
Bonus (15%): GHS 675.00
Esi Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Akua Sarpong sold GHS 15000.00
Kwame Asante is on a fixed amount
```

### In your README

**Compile-time and run-time polymorphism in my code**

Compile-time polymorphism occurs when a class has overloaded methods with the same name but different parameter lists. The compiler determines which method to execute based on the arguments supplied.

Run-time polymorphism occurs through method overriding. In my program, different employee subclasses provide their own implementations of methods such as calculating salaries or displaying employee information. Java determines which implementation to execute based on the actual object type at runtime.

This allows different employee types to be handled through a common `Employee` reference while maintaining their individual behaviours.

**Why does each employee print the correct role?**

Each employee prints the correct role because of method overriding and dynamic method dispatch. Each subclass provides its own implementation of the relevant method. When the program calls that method through an `Employee` reference, Java executes the implementation belonging to the actual object.

This allows different employee types to be processed using a common parent class while maintaining their specific behaviours.

---

## Question 4: Abstraction

Run:

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```text
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
SMS to 0209876543: Exam notice. Exam notice. Exam... (GHS 0.10)
FAILED: invalid recipient 12345 for SMS
Email to ama@st.ug.edu.gh: Your results have been release... (GHS 0.00)
Push to tok_abc123456: Library closes at 9pm. (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

### In your README

**Compiler error from new Notification(...)**

```text
Notification is abstract; cannot be instantiated
```

**Explanation**

The error occurs because `Notification` is declared as an abstract class. In Java, abstract classes cannot be instantiated directly using the `new` keyword.

Instead, concrete subclasses such as `SMSNotification`, `EmailNotification` and `PushNotification` must extend the abstract class and provide implementations of its abstract methods.

**Why is Notification an abstract class and Schedulable an interface?**

`Notification` is an abstract class because all notification types share common properties and behaviours, such as recipient information and notification-related operations. It provides a common foundation for the different notification subclasses while allowing them to implement their specific behaviours.

`Schedulable` is an interface because it defines a capability that different notification classes can implement. It specifies scheduling behaviour without requiring the implementing classes to share the same class hierarchy.

This design promotes abstraction, code reuse, flexibility and loose coupling.

---

## AI Use Statement

I used ChatGPT (OpenAI) as an AI-assisted learning tool to explain Java object-oriented programming concepts, including encapsulation, inheritance, polymorphism and abstraction. I also used it to review and improve the clarity of my README explanations. I reviewed the explanations against my assignment requirements and program outputs.
