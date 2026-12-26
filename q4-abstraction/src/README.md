# Faculty Notification System

## Run
    javac *.java
    java NotificationTest

## Compiler error from `new Notification(...)`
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

## Why `Notification` is an abstract class
Every notification **is a** notification and shares state (`recipient`, `message`)
and behaviour (the getters and `send()`). An abstract class can hold private
fields, a constructor and a `final` method, while leaving the channel-specific
parts to subclasses. An interface cannot have instance fields or constructors,
and its methods cannot be `final`.

## Why `Schedulable` is an interface
Scheduling is a **capability** that only some notifications have: SMS and email
can be scheduled, push cannot. It needs no shared state, only a method signature.
Putting `schedule()` in `Notification` would force `PushNotification` to have a
method it does not support. A class can also extend only one class but implement
many interfaces, so unrelated classes could be `Schedulable` too.
