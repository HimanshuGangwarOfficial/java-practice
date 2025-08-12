Reference: https://dzone.com/articles/how-to-customize-serialization-in-java-using-the-e

In a previous article, Everything You Need to Know About Java Serialization Explained, I explained how we can serialize/deserialize one object using the Serializable interface and explain how we can customize the serialization process using writeObject and readObject methods.

## Disadvantages of Java Serialization Process
But these customizations are not sufficient because the JVM has full control of the serialization process and those customization logics are just additions to the default serialization process. We still have to use the default serialization logic by calling ObjectOutputStream.defaultWriteObject() and ObjectInputStream.defaultReadObject() from writeObject and readObject methods. And if we do not call these default methods, our object will not be serialized/deserialized.

The default serialization process is fully recursive. So whenever we try to serialize one object, the serialization process tries to serialize all the fields (primitive and reference) with our class (except static and transient fields), which makes serialization a very slow process.

Now, let's assume we have an object with lots of fields that we do not want to serialize for some reason (these fields will always be assigned with default values). With the default serialization process, we will have to make all these fields transient but it still will not be efficient because there will a lot of checks to see if the fields are transient or not.

So as we can see, there are lots of downsides to using the default serialization process, like:

1. Customizations to serialization are not sufficient because JVM has full control of the serialization process and our customization logics are just additions to the default serialization process.
2. Default serialization process is fully recursive and slow.
3. In order to not to serialize a field, we have to declare it transient and lots of transient fields will again make the process slow.
4. We can not control how our fields will be serialized and deserialized.
5. Default serialization process does not invoke constructors while creating the object so it can not call the initialization logic provided by the constructor.

## What Is the Externalization and Externalizable Interface?
As we saw above, the default Java serialization is not efficient. We can solve some of these issues by using Externalizable interface instead of Serializable interface.

We can write your own serialization logic by implementing the Externalizable interface and overriding it's methods writeExternal() and readExternal(). But with this approach, we will not get any kind of default serialization logic from the JVM and it is up to us to provide the complete serialization and deserialization logic.

So, it is very necessary to code and test these methods carefully because it might break the serialization process. But the externalization process is very fast in comparison to the default serialization process if implemented properly.

## How Serialization Works With Externalizable Interface
As we can see above, in our example Student class, we can write your own serialization logic by implementing the Externalizable interface and overriding its methods writeExternal() and readExternal().

The object can implement the writeExternal method to save its contents by calling the methods of DataOutput for its primitive values or calling the writeObject method of ObjectOutput for objects, strings, and arrays.

The object can implement the readExternal method to restore its contents by calling the methods of DataInput for primitive types and readObject for objects, strings, and arrays. The readExternal method must read the values in the same sequence and with the same types as were written by writeExternal.

The Externalizable interface is a child interface of Serializable i.e. Externalizable extends Serializable. So if we implement Externalizable interface and override its writeExternal() and readExternal() methods, then our first preference is given to these methods over the default serialization mechanism provided by the JVM. These methods supersede customized implementations of writeObject and readObject methods. So if we also provide writeObject() and readObject(), then they will be ignored.

In the serialization process, each object to be serialized is tested for the Externalizable interface. If the object supports Externalizable, the writeExternal method is called. If the object does not support Externalizable and does implement Serializable, the object is saved using ObjectOutputStream.

When an Externalizable object is reconstructed, an instance is created using the public no-arg constructor; then the readExternal method is called. Serializable objects are restored by reading them from an ObjectInputStream.

## Note

1. When an Externizable object is reconstructed, an object is created using public no-arg constructor before the readExternal method is called. If a public no-arg constructor is not present, then a InvalidClassException is thrown at runtime.
2. Using Externalizable, we can even serialize/deserialize **transient** variables, so declaring fields transient becomes unnecessary.
3. Using Externalizable, we can even serialize/deserialize **static** variables if we need to.