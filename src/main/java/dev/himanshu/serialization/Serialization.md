Reference: https://dzone.com/articles/what-is-serialization-everything-about-java-serial

## What Are Serialization and Deserialization?

In Java, we create several objects that live and die accordingly, and every object will certainly die when the JVM dies. But sometimes, we might want to reuse an object between several JVMs or we might want to transfer an object to another machine over the network.

Well, serialization allows us to convert the state of an object into a byte stream, which then can be saved into a file on the local disk or sent over the network to any other machine. And deserialization allows us to reverse the process, which means reconverting the serialized byte stream to an object again.

In simple words, object serialization is the process of saving an object's state to a sequence of bytes and deserialization is the process of reconstructing an object from those bytes. Generally, the complete process is called serialization, but I think it is better to classify both as separate for more clarity:

 Note: The serialization process is platform independent, an object serialized on one platform can be deserialized on a different platform.


## Only Classes That Implement Serializable Can Be Serialized
Similar to the Cloneable interface for Java cloning, in serialization we have one marker interface, Serializable, which works like a flag for the JVM. Any class that implements Serializable interface directly or through its parent can be serialized, and classes that do not implement Serializable can not be serialized.

Java's default serialization process is fully recursive, so whenever we try to serialize one object, the serialization process try to serialize all the fields (primitive and reference) with our class (except static and transient fields).

Note: When a class implements the Serializable interface, all its sub-classes are serializable as well. But when an object has a reference to another object, these objects must implement the Serializable interface separately. If our class is having even a single reference to a non Serializable class then JVM will throw NotSerializableException.


## Why Is Serializable Not Implemented by Object?
Now, the question arises: If Serialization is very basic functionality and any class that does not implement Serializable can not be serialized, then why is Serializable not implemented by the Object itself? In this way, all our objects could be serialized by default.

The Object class does not implement Serializable interface because we may not want to serialize all the objects, e.g. serializing a thread does not make any sense because thread running in my JVM would be using my system's memory, persisting it and trying to run it in your JVM would make no sense.

## The Transient and Static Fields Do Not Get Serialized
If we want to serialize one object but do not want to serialize specific fields, then we can mark those fields as transient.

All the static fields belong to the class instead of the object, and the serialization process serializes the object so static fields can not be serialized.

1. Serialization does not care about access modifiers of the field such as private. All non transient and non static fields are considered part of an object's persistent state and are eligible for serialisation.
2. We can assign values to final fields in conscrutors only and serialization process do not invoke any constructor but still it can assign values to final fields.

## What Is serialVersionUID? And Why Should We Declare It?
Suppose we have a class and we have serialized its object to a file on the disk, and due to some new requirements, we added/removed one field from our class. Now, if we try to deserialize the already serialized object, we will get InvalidClassException; why?

We get it because, by default, the JVM associates a version number to each serializable class to control the class versioning. It is used to verify that the serialized and deserialized objects have the same attributes and thus are compatible with deserialization. The version number is maintained in a field called serialVersionUID. If a serializable class doesn't declare a serialVersionUID, the JVM will generate one automatically at run-time.

If we change our class structure, e.g. remove/add fields, that version number also changes, and according to the JVM, our class is not compatible with the class version of the serialized object. That's why we get the exception, but if you really think about it, why should it be thrown just because I added a field? Couldn't the field just be set to its default value and then written out next time?

Yes, it can be done by providing the serialVersionUID field manually and ensuring it is always the same. It is highly recommended that each serializable class declares its serialVersionUID as the generated one is compiler dependent and thus may result in unexpected InvalidClassExceptions.

You can use a utility that comes with the JDK distribution called serialver to see what that code would be by default (it is just the hash code of the object by default).

## Customizing Serialization and Deserialization With writeObject and readObject Methods
The JVM has full control for serializing the object in the default serialization process, but there are lots of downsides to using the default serialization process, some of which are:

It can not handle the serialization of fields that are not serializable.
Deserialization process does not invoke constructors while creating the object so it can not call the initialization logic provided by the constructor.
But we can override this the default serialization behavior inside our Java class and provide some additional logic to enhance the normal process. This can be done by providing two methods, writeObject and readObject, inside the class that we want to serialize.


## Stopping Serialization and Deserialization
Suppose we have a class that got the serialization capability from its parent, which means our class extends from another class that implements Serializable.

It means anybody can serialize and deserialize the object of our class. But what if we do not want our class to be serialized or deserialized? For example, what is our class is a singleton and we want to prevent any new object creation? Remember that the deserialization process creates a new object.

To stop the serialization for our class, we can, once again, use the above private methods to just throw the NotSerializableException. Any attempt to serialize or deserialize our object will now always result in the exception being thrown. And since those methods are declared as private, nobody can override your methods and change them.

````java
private void writeObject(ObjectOutputStream oos) throws IOException {
  throw new NotSerializableException("Serialization is not supported on this object!");
}

private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
  throw new NotSerializableException("Serialization is not supported on this object!");
}
````
However, this is a violation of the Liskov Substitution Principle. And writeReplace and readResolve methods can be used to achieve singleton-like behaviours. These methods are used to allow an object to provide an alternative representation for itself within an ObjectStream. In simple words, readResolve can be used to change the data that is deserialized through the readObject method, and writeReplace can be used to change the data that is serialized through writeObject.

            +--------------------+
            |   writeReplace()   |  <-- (optional)
            +--------------------+
                      |
            +--------------------+
            |  writeObject(oos)  |  <-- (optional)
            +--------------------+
                      |
            +--------------------+
            | defaultWriteObject |  <-- actual field serialization
            +--------------------+

   ... Serialization complete ...

            +--------------------+
            |  readObject(ois)   |  <-- (optional)
            +--------------------+
                      |
            +--------------------+
            | defaultReadObject  |  <-- actual field deserialization
            +--------------------+
                      |
            +--------------------+
            |   readResolve()    |  <-- (optional)
            +--------------------+

## Notes:
1. Static and transient fields are not serialized unless you handle them manually in writeObject() / readObject().

2. final fields can be serialized, but values are assigned via reflection (not constructor).

3. If your class implements Externalizable, all of the above are skipped, and only writeExternal() / readExternal() are used.

