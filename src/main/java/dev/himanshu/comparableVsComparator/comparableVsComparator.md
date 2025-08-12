##  Comparator vs Comparable
The Comparable interface is a good choice to use for defining the default ordering, or in other words, if it’s the main way of comparing objects.

So why use a Comparator if we already have Comparable?

There are several reasons why:

1. Sometimes we can’t modify the source code of the class whose objects we want to sort, thus making the use of Comparable impossible
2. Using Comparators allows us to avoid adding additional code to our domain classes
3. We can define multiple different comparison strategies, which isn’t possible when using Comparable

### The main difference between Comparable and Comparator is:

1. **Comparable**: It is used to define the natural ordering of the objects within the class.
2. **Comparator**: It is used to define custom sorting logic externally.