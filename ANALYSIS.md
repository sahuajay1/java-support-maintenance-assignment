# Task 2 Analysis

## 1. What is the exact cause of ConcurrentModificationException in Java?

ConcurrentModificationException occurs when a collection is modified while it is being iterated using an Iterator, enhanced for-loop, or stream operation.

Examples:
- Adding elements
- Removing elements
- Updating collection structure during iteration

The iterator detects structural modification and throws ConcurrentModificationException.

---

## 2. What code pattern at line 142 most likely triggered this error?

Most likely code pattern:

```java
for (Transaction tx : transactions) {
    if (tx.isInvalid()) {
        transactions.remove(tx);
    }
}
```
The collection is modified while iterating over it.

---


## 3. Provide the minimal code change that resolves this safely.

```java
Iterator<Transaction> iterator = transactions.iterator();

while (iterator.hasNext()) {
    Transaction tx = iterator.next();

    if (tx.isInvalid()) {
        iterator.remove();
    }
}
```

Using iterator.remove() safely removes elements during iteration without throwing ConcurrentModificationException.