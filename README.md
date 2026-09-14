# Artwork Exhibition Builder

Simple Java project made to show how the Builder pattern works. The program creates different art exhibitions with a title, place, dates, artworks, lighting and ticket price.

## Pattern parts

- Product: `Exhibition`
- Builder: `ExhibitionBuilder`
- Director: `ExhibitionDirector`
- Client: `Application`

The builder uses method chaining, for example:

```java
Exhibition exhibition = new ExhibitionBuilder()
        .title("Colors of Astana")
        .venue("City Youth Gallery")
        .curator("Aliya Bekova")
        .ticketPrice(2500)
        .build();
```

The Director creates student and premium exhibitions. The Builder can also be used directly to create a custom one.

## How to run

You need Java 17 and Maven.

```bash
mvn clean test
mvn exec:java
```

You can also open the project in IntelliJ IDEA and run `Application.java`.

## Clean Code used

### 1. Clear names

The methods have understandable names.

```java
// Bad
setD(a, b)

// Used in project
dates(opening, closing)
```

### 2. Small methods

Validation is moved to a small method instead of repeating the same code.

```java
requireText(title, "Title");
```

### 3. Validation

`build()` checks the data before creating an exhibition.

```java
if (artworks.isEmpty()) {
    throw new IllegalStateException("Exhibition must contain at least one artwork");
}
```

### 4. No magic numbers

Ticket prices are stored in named constants.

```java
private static final int STUDENT_TICKET_PRICE = 1_000;
```

### 5. Separate responsibilities

Before, everything could be written in `Application`. In this project each class has its own job: `Exhibition` stores data, the Builder creates it, the Director has ready configurations, and `Application` runs the examples.

### 6. Immutable product

The list is copied so it cannot be changed after building.

```java
this.artworks = List.copyOf(artworks);
```

## Tests

The tests check normal exhibition creation, method chaining and invalid data.
