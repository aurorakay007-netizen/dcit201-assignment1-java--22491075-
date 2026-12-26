# MoMoWallet

A simple mobile money wallet in Java that shows encapsulation.

## Files
- `MoMoWallet.java` is the wallet class.
- `WalletTest.java` is a demo that exercises every rule.

## Run
```
javac MoMoWallet.java WalletTest.java
java WalletTest
```

## Why there is no `setBalance()`

A setter would let any code write `wallet.setBalance(1_000_000)`. That skips every rule
the wallet has: nobody would need a deposit, the PIN would never be checked, and the
transaction count and daily limit would not be updated. The balance should only change
as a result of a real event (a deposit, a withdrawal or a transfer), and each of those
methods checks the rules first. With no setter, the only way to change the balance is
through those checked methods.

## Why there is no `getPin()`

The PIN is a secret. If the class could hand it out, any code that has the wallet object
(a buggy screen, a log statement, a third-party library) could read it, print it or send
it somewhere. The class never needs to give the PIN away, because it only has to compare
a PIN that someone types in against the stored one. That is why `withdraw`, `transfer`
and `changePin` take a PIN as input and do the comparison inside the class.
(A real system would also store a hash of the PIN, not the PIN itself.)

## What could go wrong if `balance` were public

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
