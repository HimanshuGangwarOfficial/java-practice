## 1. Strategy Pattern
“Define a family of algorithms, encapsulate each one, and make them interchangeable. Strategy lets the algorithm vary independently from clients that use it.”

In enterprise applications, you will often have objects that use multiple algorithms to implement some business requirements:
1. Number sorting class that supports multiple sorting algorithms, such as bubble sort, merge sort, and quick sort
2. A file compression class can support different compression algorithm, such as ZIP, GZIP, LZ4, or even a custom compression algorithm.
3. Data encryption class that encrypts data using different encryption algorithms, such as AES, TripleDES, and Blowfish.

The following example shows the structure of one such class that supports multiple algorithms to encrypt data:

```java
public class Encryptor {
    private String algorithmName;
    private String plainText;
    public Encryptor(String algorithmName){
       this.algorithmName=algorithmName;
   }
    public void encrypt(){
        if (algorithmName.equals("Aes")){
            System.out.println("Encrypting data using AES algorithm");
            /*Code to encrypt data using AES algorithm*/
        }
       else if (algorithmName.equals("Blowfish")){
            System.out.println("Encrypting data using Blowfish algorithm");
            /*Code to encrypt data using Blowfish algorithm */
        }
        /*More else if statements for other encryption algorithms*/
    }
   /*Getter and setter methods for plainText*/
        
}
```

* As you can see, our Encryptor class is a clear violation of the Open Closed principle

### Participants of the Strategy Pattern
* **Strategy (EncryptionStrategy):** Is an interface common to all supported algorithm-specific classes.
* **ConcreteStrategy (AesEncryptionStrategy and BlowfishEncryptionStrategy):** Implements the algorithm using the Strategy interface.
* **Context (Encryptor):** Provides the interface to client for encrypting data. The Context maintains a reference to a Strategy object and is instantiated and initialized by clients with a ConcreteStrategy object.

## 2. Observer Pattern
“Define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.”

1. Twitter is a great example of the Observer Pattern. You follow a user and when that user tweets, you along with all other followers of that user receive the tweet. Here, the user account you are following is the publisher and your twitter account along with the other followers are the subscribers. As with any other subscriber, when you unfollow the user, you stop receiving tweets of the user.
2. The only difference – In this pattern we will refer publisher as subject and subscriber as observer.
3. The Observer Pattern facilitates communication between decoupled objects. It defines relationship between objects – usually a single subject having a one-to-many relationship with multiple observers so that when the state of the subject changes, all its observers are notified accordingly.

However, GoF doesn’t limit relationship between one subject with multiple registered observers. One observer can register itself with multiple subjects to receive notifications from them. Also, a subject can itself be an observer of another subject resulting in a chain of observers. However, this is not recommended as it can be the cause of debugging nightmares and result in memory leakage issues

### Participants of the Observer Pattern
Let’s now summarize the participants of the Observer pattern.

consider a scenario of an online auction application that enables registered users to bid on auctioned products. The application enables bidders to optionally opt to receive notifications through email or SMS whenever another bidder places a higher bid amount on a product. A bidder who is not interested in bidding on the product can opt out from receiving further notifications.

* **Subject (Subject interface):** Provides an interface to attach and detach Observer objects.
* **ConcreteSubject (Product class):** Implements the Subject interface. A ConcreteSubject sends notification to Observer objects when its state change.
* **Observer (Observer interface):** Provides an interface for objects that should be notified of changes in a Subject.
* **ConcreteObserver (Bidder class):** Implements Observer to receive notifications from the Subject and keep its state consistent with the state of the Subject.


## 3. Chain of Responsibility Pattern

“Avoid coupling the sender of a request to its receiver by giving more than one object a chance to handle the request. Chain the receiving objects and pass the request along the chain until an object handles it.”

What the Chain of Responsibility pattern states is – decouple the client who sends the request to the object that handles it. The solution is a list of handler objects, also known as responding objects each capable to deal with a specific nature of request. If one handler object can’t handle a request, it passes it to the next object in the chain. At the end of the chain, there will be one or more generic handler objects implementing default behavior for the request.


## 4. Iterator Pattern
“Provide a way to access the elements of an aggregate object sequentially without exposing its underlying representation.”

### Participants of the Iterator Pattern
Consider a situation where you need to store information of the GoF design patterns in an application that other components will be using either to print out information about a pattern or publish it on a Web page. For this requirement we can model a _DesignPattern_ class to represent a design pattern. Next, we will start with an interface for the collection that will store _DesignPattern_ objects. Let’s, name it _PatternAggregate_. We can then model a concrete class, named as _PatternAggregateImpl_ that will implement _PatternAggregate_. Objects of this class will be responsible for storing _DesignPattern_ elements and creating its iterator. Next, we create an interface for the iterator as _PatternIterator_ to declare the methods for traversing the elements. We will implement the methods in the concrete sub class _PatternIteratorImpl_.

In the context of our example, let’s summarize the participants of the Iterator pattern.

* **Aggregate (PatternAggregate)**: Is an interface that declares the methods to create and return an iterator.
* **ConcreteAggregate (PatternAggregateImpl)**: Is a concrete class that implements the Aggregate interface to create and return an iterator.
* **Iterator (PatternIterator)**: Is an interface with methods to allow clients to access and traverse elements.
* **ConcreteIterator (PatternIteratorImpl)**: Is a concrete class that implements the Iterator interface. Objects of this class keeps track of the elements and implements access and traversal operations on the elements.