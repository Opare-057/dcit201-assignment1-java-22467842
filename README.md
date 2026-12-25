# DCIT 201 Assignment 1: OOP in Java

**Name:** Wilson Oparebea Kumi  
**Student ID:** 22467842  
**Repository:** https://github.com/Opare-057/dcit201-assignment1-java-22467842

## AI statement
I used Claude (an AI tool by Anthropic) to explain concepts and error messages.

## Question 1: Encapsulation
Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 1000 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Withdraw more than balance: false
Withdraw over daily limit: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Old PIN after change: false
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 6500.00 | transactions: 3
Kofi Boateng (055****543): GHS 1000.00 | transactions: 1
```

**Why is there no setBalance() or getPin()?** A setBalance() would let any code set any balance and skip the rules. The balance should only change through deposit, withdraw and transfer, which check the rules. A getPin() would let other code read the secret PIN. The class only needs to compare a PIN, never to hand it out.

**If balance were public**, code could write `wallet.balance = 1000000;` or make it negative, with no PIN, no daily limit and no transaction counted.

## Question 2: Inheritance
Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```

Class hierarchy:

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Overriding getRegistrationNumber() in Taxi gives:

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in Vehicle, so no subclass may override it.

## Question 3: Polymorphism
Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Ama Mensah | Salaried | GHS 4500.00
H002 | Kofi Boateng | Hourly | GHS 3500.00
C003 | Esi Owusu | Commission | GHS 2750.00
I004 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 11950.00
Default bonus: GHS 450.00
15% bonus: GHS 675.00
Ama Mensah is on a fixed amount.
Kofi Boateng worked 170.0 hours.
Esi Owusu sold GHS 15000.00.
Yaw Asante is on a fixed amount.
```

**Compile-time polymorphism:** the two overloaded `calculateBonus` methods in Payroll. The compiler picks one from the arguments.

**Run-time polymorphism:** `calculatePay()` and `getRole()` are overridden in subclasses and called through `Employee` references in `toString()` and `totalPayroll()`.

**Why is each role correct in an Employee[] array?** At run time Java uses the actual class of each object to choose the method body (dynamic method dispatch).

## Question 4: Abstraction
Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures resume on Monday. (GHS 0.05)
SMS to 0559876543: Reminder: submit your work. Re... (GHS 0.10)
Email to student@st.ug.edu.gh: Your exam timetable is now ava... (GHS 0.00)
Push to tok_abc12345: New notice posted. (GHS 0.00)
FAILED: invalid SMS recipient 12345
FAILED: invalid Email recipient student.ug@edu
FAILED: invalid Push recipient tok_1
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0559876543 scheduled for 2027-01-11 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

Trying `new Notification("0241234567", "Hi")` in main gives:

```
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

Notification is abstract and has methods with no bodies, so Java does not allow an object of it to be created.

**Abstract class vs interface:** Notification is an abstract class because all notifications share fields, a constructor, getters and the final send() method. Schedulable is an interface because it is only an ability that some classes have (SMS and email, not push). A class can extend only one class but can also implement interfaces.
