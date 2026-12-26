# Payroll System

## Class hierarchy

```
Employee            (salaried: pay = monthly salary)
├── HourlyEmployee      (160 h at normal rate, extra hours at 1.5x)
├── CommissionEmployee  (base salary + sales * rate)
└── Intern              (fixed GHS 1,200 stipend, overrides only getRole())
```

## How to run

```
javac *.java
java PayrollTest
```

## Sample output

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

## Compile-time polymorphism (method overloading)

The two `Payroll.calculateBonus` methods share a name but have different
parameter lists: `calculateBonus(Employee e)` and
`calculateBonus(Employee e, double percent)`. The compiler looks at the number
and types of the arguments in each call and decides which method is called
before the program runs. `PayrollTest` calls both versions, and the
one-argument version simply calls the two-argument one with `10`.

## Run-time polymorphism (method overriding)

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

## Why each employee prints the correct role even though the array type is Employee[]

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
commission employees would wrongly show their base value (0 for the hourly
employee), and the role would always be "Salaried".
