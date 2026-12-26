# DCIT 201 Assignment 1 (Java)

**Name:** Affram Kelvin Augustine Selorm  
**Student ID:** 22491075  
**Repository:** https://github.com/aurorakay007-netizen/dcit201-assignment1-java--22491075-.git

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
=== DEPOSITS ===
Deposit 3000 into Ama -> SUCCESS
Deposit -50 into Ama -> REJECTED

=== WITHDRAWALS ===
Ama withdraws 200 with wrong PIN -> REJECTED
Ama withdraws 200 with correct PIN -> SUCCESS

=== TRANSFER ===
Ama sends 500 to Kofi -> SUCCESS
Ama sends to herself (invalid) -> REJECTED
Ama sends to null (invalid) -> REJECTED

=== LIMITS ===
Ama withdraws 10000 (more than balance) -> REJECTED
Ama withdraws 4500 (breaks daily limit) -> REJECTED

=== PIN CHANGE ===
Change PIN with wrong old PIN -> REJECTED
Change PIN to 'abc' (invalid) -> REJECTED
Change PIN 1234 -> 5555 -> SUCCESS
Withdraw 100 with old PIN -> REJECTED
Withdraw 100 with new PIN -> SUCCESS

=== INVALID PHONE NUMBER ===
Caught: Phone number must start with 0 and must be 10 digits

=== INVALID PIN ===
Caught: PIN must be exactly 4 digits

=== FINAL WALLETS ===
Ama Mensah (024****754): GHS 7200.00  | transactions: 5
Kofi Boateng (055****510): GHS 500.00  | transactions: 1
```

### Answers

A simple mobile money wallet in Java that shows encapsulation.

#### Why there is no `setBalance()`

A setter would let any code write `wallet.setBalance(1_000_000)`. That skips every rule
the wallet has: nobody would need a deposit, the PIN would never be checked, and the
transaction count and daily limit would not be updated. The balance should only change
as a result of a real event (a deposit, a withdrawal or a transfer), and each of those
methods checks the rules first. With no setter, the only way to change the balance is
through those checked methods.

#### Why there is no `getPin()`

The PIN is a secret. If the class could hand it out, any code that has the wallet object
(a buggy screen, a log statement, a third-party library) could read it, print it or send
it somewhere. The class never needs to give the PIN away, because it only has to compare
a PIN that someone types in against the stored one. That is why `withdraw`, `transfer`
and `changePin` take a PIN as input and do the comparison inside the class.
(A real system would also store a hash of the PIN, not the PIN itself.)

#### What could go wrong if `balance` were public

1. **Anyone could change it directly.** `wallet.balance = 999999;` creates money from
   nothing, and `wallet.balance = 0;` wipes out someone's savings, with no PIN needed.
2. **Rules could be bypassed.** `wallet.balance -= 50000;` skips the PIN check, the
   daily limit and the "not more than the balance" check, and can make the balance
   negative.
3. **The data would become inconsistent.** Balance, `withdrawnToday` and
   `transactionCount` must change together. Direct writes would update one and not the
   others, so the records would no longer match.
4. **Bugs would be hard to find.** Any line of code anywhere could have changed the
   value, so there is no single place to look or to add a check.
5. **The class could never change safely.** If the balance were later stored in pesewas
   as a `long` (to avoid `double` rounding errors), every piece of outside code that
   used the field would break. With a private field and a getter, only the class changes.

Keeping the field private forces every change through methods that enforce the rules,
and the class can guarantee that the balance is always valid.

## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Vehicle: Reg: GR-0001-24 | Capacity: 10
  Fare for 20 km: GHS 35.00

Trotro: Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
  Fare for 20 km: GHS 18.00

Taxi: Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 39.60

IntercityBus: Reg: AS-4321-24 | Capacity: 50 | Company: OA Travel & Tours
  Fare for 20 km: GHS 50.00

VipBus: Reg: GW-9999-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 75.00
```

### Answers

#### Class hierarchy

```
Vehicle
├── Trotro          (adds route; fare = baseFare + 0.80 * km)
├── Taxi            (capacity fixed at 4; fare +20% if A/C)
└── IntercityBus    (adds company; inherits Vehicle's calculateFare)
    └── VipBus      (adds hasWifi; fare = 1.5 * IntercityBus fare)
```

#### Trying to override `getRegistrationNumber()` in Taxi

I added this to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

Compiler error:

```
Taxi.java:15: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

### Explanation

In `Vehicle`, `getRegistrationNumber()` is declared `public final`. The `final`
modifier on a method means no subclass may override it. Since `Taxi` extends
`Vehicle`, the compiler rejects any attempt to redefine the method, even with
`@Override`. This is deliberate: a registration number is a vehicle's identity,
so every subclass must return exactly the value `Vehicle` stored, and the
method's behaviour cannot be changed. This matches the field being
`private final`, which makes the value fixed at construction. Subclasses can
still read it through the public getter (as `Vehicle.getDetails()` does) but
cannot alter how it is returned.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
=== Staff ===
ID: S001 | Name: Kwame Mensah | Role: Salaried | Pay: GHS 4,500.00
ID: H002 | Name: Ama Serwaa | Role: Hourly | Pay: GHS 2,850.00
ID: C003 | Name: Kofi Boateng | Role: Commission | Pay: GHS 3,500.00
ID: I004 | Name: Efua Owusu | Role: Intern | Pay: GHS 1,200.00

Total payroll: GHS 12,050.00

Bonus for Ama Serwaa
  Default (10%): GHS 285.00
  At 15%:        GHS 427.50

=== Descriptions ===
Kwame Mensah is on a fixed amount.
Ama Serwaa worked 180.0 hours this month.
Kofi Boateng sold GHS 40,000.00 this month.
Efua Owusu is on a fixed amount.
```

### Answers

#### Class hierarchy

```
Employee            (salaried: pay = monthly salary)
├── HourlyEmployee      (160 h at normal rate, extra hours at 1.5x)
├── CommissionEmployee  (base salary + sales * rate)
└── Intern              (fixed GHS 1,200 stipend, overrides only getRole())
```

#### Compile-time polymorphism (method overloading)

The two `Payroll.calculateBonus` methods share a name but have different
parameter lists: `calculateBonus(Employee e)` and
`calculateBonus(Employee e, double percent)`. The compiler looks at the number
and types of the arguments in each call and decides which method is called
before the program runs. `PayrollTest` calls both versions, and the
one-argument version calculates the default 10% bonus directly.

#### Run-time polymorphism (method overriding)

`calculatePay()` and `getRole()` are declared in `Employee` and overridden in
`HourlyEmployee`, `CommissionEmployee` (both methods) and `Intern` (only
`getRole()`). Calls such as `e.calculatePay()` in `totalPayroll()` and in
`toString()` are not resolved until the program runs, when the JVM looks at the
actual object and runs that class's version. `Employee.toString()` is also
overridden from `Object`, and it is the same dynamic dispatch that makes
`System.out.println(e)` use the right `toString()`.

`describe()` uses `instanceof` pattern matching, which checks the real type of
the object at run time. It is not polymorphism by overriding, but it also
depends on the object's actual class rather than the variable's declared type.

#### Why each employee prints the correct role even though the array type is Employee[]

The type `Employee[]` only decides which methods the compiler allows us to
call (`getRole()`, `calculatePay()`, etc.). It does not decide which version
of them runs. Java uses dynamic method dispatch: when `getRole()` is called on
`staff[1]`, the JVM checks the object that is really stored there, which is a
`HourlyEmployee`, and runs `HourlyEmployee.getRole()`, which returns
"Hourly". The same happens for the other objects, so each prints its own role
and pay.

`Employee.toString()` is written once and calls `getRole()` and
`calculatePay()` instead of using the private fields. Because those calls are
dispatched on the real object, the one `toString()` method prints the right
values for all four types. If it read `monthlySalary` directly, the hourly and
commission employees would wrongly show their base value (for the hourly
employee that is the hourly rate, 15.00), and the role would always be "Salaried".

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Lectures start at 8am. (cost: GHS 0.05)
Email to ama@example.com: Your semester results are now ... (cost: GHS 0.00)
Push to tok_abc12345: Library closes at 10pm. (cost: GHS 0.00)
FAILED: Invalid SMS recipient: 12345
SMS to 0551234567: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (cost: GHS 0.10)
Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to ama@example.com scheduled for 2027-01-15 09:00
SMS to 0551234567 scheduled for 2027-01-15 09:00
```

### Answers

#### Compiler error from `new Notification(...)`
I added this line to `main` in a temporary `Main.java`:

    Notification n = new Notification("0241234567", "Hello");

`javac` reported:

    Main.java:3: error: Notification is abstract; cannot be instantiated
            Notification n = new Notification("0241234567", "Hello");
                             ^
    1 error

**Explanation:** `Notification` is declared `abstract`. Its methods `getChannel()`,
`isValidRecipient()` and `getCost()` have no bodies, so a plain `Notification`
object would not know how to run them, even though `send()` calls them.
Java therefore only allows objects of concrete subclasses. A variable of type
`Notification` can still hold them:

    Notification n = new SmsNotification("0241234567", "Hello");

#### Why `Notification` is an abstract class
Every notification **is a** notification and shares state (`recipient`, `message`)
and behaviour (the getters and `send()`). An abstract class can hold private
fields, a constructor and a `final` method, while leaving the channel-specific
parts to subclasses. An interface cannot have instance fields or constructors,
and its methods cannot be `final`.

#### Why `Schedulable` is an interface
Scheduling is a **capability** that only some notifications have: SMS and email
can be scheduled, push cannot. It needs no shared state, only a method signature.
Putting `schedule()` in `Notification` would force `PushNotification` to have a
method it does not support. A class can also extend only one class but implement
many interfaces, so unrelated classes could be `Schedulable` too.
