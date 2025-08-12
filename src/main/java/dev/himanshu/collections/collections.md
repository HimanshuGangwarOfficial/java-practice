![img.png](img.png)

## Fail-Fast Iterator

### What does "fail-fast" mean?
* “Fail-fast” means the iterator fails immediately and explicitly if it detects a modification that would make iteration unsafe or unpredictable.
* This is a runtime safeguard against concurrent modification bugs.
* If you're looping through a collection, and you add or remove entries directly (not through the iterator), Java will throw an exception to prevent unpredictable behavior.

### Unsafe Modification

```java
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");

for (String item : list) {
    if (item.equals("A")) {
        list.remove(item); // ❌ Structural modification outside iterator
    }
}

//Exception in thread "main" java.util.ConcurrentModificationException
```

### Safe Way: Use Iterator's remove()

```java
Iterator<String> iterator = list.iterator();

while (iterator.hasNext()) {
    String item = iterator.next();
    if (item.equals("A")) {
        iterator.remove(); // ✅ Safe structural modification
    }
}
```

### How it works internally
* Java collections keep a field called **modCount** — a count of **structural** modifications.
* When you create an iterator, it stores the current **modCount**.
* On each **next()** or **hasNext()**, the iterator compares the current modCount to the stored one.
    * If they're different, it means the collection was structurally modified → it throws **ConcurrentModificationException**.

###  Structural vs. Non-Structural Modifications
* Non-structural changes (like updating a value in a Map, or replacing an element in a list) do not cause this exception.
* Structural changes (like adding/removing keys from a Map, adding/removing elements from a Set or List) do.

### Summary
* A fail-fast iterator throws ConcurrentModificationException if the collection is structurally modified after the iterator is created, except through the iterator itself.
* This is a design to prevent bugs and maintain consistency while iterating.
* To avoid this: use the iterator’s own remove() method or use concurrent collections like CopyOnWriteArrayList or ConcurrentHashMap for multi-threaded scenarios.



## How for-each works internally

The Code:
```java
for (String item : list) {
    System.out.println(item);
}
```

is syntactic sugar for this:

```java
Iterator<String> iterator = list.iterator();
while (iterator.hasNext()) {
    String item = iterator.next();
    System.out.println(item);
}
```
So when you write a for-each loop, you're still using the iterator, and it still calls hasNext() and next(), even though you're not writing those calls explicitly.

#### Now Question arises that, since for-each loop is also using iterator internally then why it throws ConcurrentModificationException
* The for-each loop creates an iterator internally.
* You are not using that iterator to remove elements.
* Instead, you're calling list.remove("A") directly on the list.
* This causes modCount to change.
* On the next loop iteration, when the internal iterator's next() is called, it detects the mismatch in modCount.
* ConcurrentModificationException is thrown.