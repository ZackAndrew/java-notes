# Java Core

## equals / hashCode

- `equals()` and `hashCode()` always have to be changed together.
- Equal objects always have the same `hashCode`, but equal `hashCode` doesn't mean equal objects.
- `HashSet` finds the bucket by `hashCode`, then uses `equals` to find the object inside it.

## Immutable class

1. The class has to be `final` to prevent changing its behavior in a child class.
2. No setters or methods that change the state.
3. Fields have to be `private final`.
4. Mutable fields have to be copied in the constructor.
5. Getters must not expose mutable objects (return a copy or an unmodifiable collection).

```java
public final class Car {
    private final List<Detail> details;

    public Car(List<Detail> details) {
        this.details = List.copyOf(details);
    }

    public List<Detail> getDetails() {
        return details; // safe: List.copyOf returns an unmodifiable list
    }
}
```

`Detail` has to be immutable too: `List.copyOf` copies the list, not the elements.

## String pool

Equal `String` literals are stored in the String pool, so that they have only one copy in memory.

```java
String a = "hel" + "lo";
String b = "hello";
String part = "hel";
String c = part + "lo";

a == b       // true
b == c       // false
b.equals(c)  // true
```

- `==` compares references, `equals` compares content. Always compare Strings with `equals`.
- Concatenation with a non-final variable happens at runtime and creates a new object.
