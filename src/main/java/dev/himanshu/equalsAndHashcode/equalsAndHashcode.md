References:

(Watch in Sequence)
1. https://youtu.be/JqOCsnu-Ios?si=1n7qF1PVBmZGs9C1
2. https://youtu.be/n-KC2WqvG_k?si=sEpk3RCOiv5QIl7D
3. https://youtu.be/XhK6LG3JbFU?si=bt2b-e6L0RcPhF1y
4. https://youtu.be/Y1uGGTrBYKw?si=p5hizIKavZDTk1rO

## 
1. hashCode() Method is present in Object class like :public native int hashCode();
2. It's a native method and its implementation is written in C/C++ language.
3. For each object is return unique random integer. (Not always possible)


Note:
1. String class has override the equals() and hashCode() methods
2. But String's class hashcode method does not always return different hashcode for different strings
ex: String s1 = "FB";
    String s2 = "Ea"
    s1 and s2 hashCode will always be same.
3. When we override equals() and hashCode() methods then it is possible that two different object can have same hashcode.


## Some principles of equals() method of Object class : 
If some other object is equal to a given object, then it follows these rules:
1. **Reflexive** : for any reference value a, a.equals(a) should return true.
2. **Symmetric** : for any reference values a and b, if a.equals(b) should return true then b.equals(a) must return true.
3. **Transitive** : for any reference values a, b, and c, if a.equals(b) returns true and b.equals(c) returns true, then a.equals(c) should return true.
4. **Consistent** : for any reference values a and b, multiple invocations of a.equals(b) consistently return true or consistently return false, provided no information used in equals comparisons on the object is modified.


## The general contract of hashCode is:
1. During the execution of the application, if hashCode() is invoked more than once on the same Object then it must consistently return the same Integer value, provided no information used in equals(Object) comparison on the Object is modified. It is not necessary that this Integer value to be remained same from one execution of the application to another execution of the same application.
2. If two Objects are equal, according to the equals(Object) method, then hashCode() method must produce the same Integer on each of the two Objects.
3. If two Objects are unequal, according to the equals(Object) method, It is not necessary the Integer value produced by hashCode() method on each of the two Objects will be distinct. It can be same but producing the distinct Integer on each of the two Objects is better for improving the performance of hashing based Collections like HashMap, HashTable...etc.