# Vehicle Hierarchy

## Class hierarchy

```
Vehicle
├── Trotro          (adds route; fare = baseFare + 0.80 * km)
├── Taxi            (capacity fixed at 4; fare +20% if A/C)
└── IntercityBus    (adds company; inherits Vehicle's calculateFare)
    └── VipBus      (adds hasWifi; fare = 1.5 * IntercityBus fare)
```

## How to run

```
javac *.java
java VehicleTest
```

## Sample output (20 km trip)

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

## Trying to override `getRegistrationNumber()` in Taxi

I added this to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

Compiler error:

```
Taxi.java:14: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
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
