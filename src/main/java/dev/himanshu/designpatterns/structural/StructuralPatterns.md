## 1. Decorator Pattern
“Attach additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality.”


While thinking about extending functionality, the first thing which is likely to occur to a new programmer is inheritance. However, inheritance may not be the ideal solution in all situations. When you inherit functionality through subclassing, the functionality is statically set at compile time and it doesn’t always lead to the most flexible nor maintainable designs. If you need to add new features, code modifications are required, which is a violation of the Open Closed Principle.

Instead, you can attach new responsibility to an object dynamically. This is exactly the intended use of the decorator pattern.  Per the Gang of Four – “Attach additional responsibilities to an object dynamically”.  But how do you do this? By using Composition. With composition, you can dynamically add multiple new responsibilities to objects at run time. The great thing here is that the object doesn’t need to be aware of it, and your design conforms to the Open Closed Principle.

### Participants of the Decorator Pattern

Consider a florist who sells flower bouquets, such as rose bouquet, orchid bouquet, and so on. When a customer walks in, the florist describes the bouquets and tells their prices. We can model the requirements with a _FlowerBouquet_ abstract base class and subclasses for specific bouquets.

![img.png](img.png)

Customers, in addition to a bouquet, can ask the florist to decorate it with paper wrappings, ribbon bows, and glitters for which the florist charges extra. To address the new requirement, we can add new subclasses of FlowerBouquet, one each to represent a bouquet with an additional decoration, and this is how our design looks like now.

![img_1.png](img_1.png)


What we have is “_class explosion_” and that too while adding only a single decoration to a bouquet. Imagine representing a bouquet with multiple decorations, for example, a rose bouquet with both ribbon bow and glitter, or an orchid bouquet with a paper wrap, ribbon bow, and glitter. Some more considerations:

* What if we want a rose bouquet with double paper wrap?
* What if we want to add a new lily bouquet?
* What if we want to add new ornamental leaves decoration?

Clearly, our design is flawed, but this is an ideal use case for the decorator pattern. By using the decorator pattern, we can create a flower bouquet and dynamically decorate it with any numbers of features at run time. Without the flower bouquet knowing it that is “being decorated”. For that, we will create an abstract base class _FlowerBouquet_ and specific subclasses _RoseBouquet_ and _OrchidBouquet_ to extend from it. We will also create an abstract _FlowerBouquetDecorator_ class to extend _FlowerBouquet_. For each decorator, we will create the _Glitter_, _PaperWrapper_, and _RibbonBow_ classes to extend from _FlowerBouquetDecorator_. This is how the design will be

![img_2.png](img_2.png)


In the diagram above, the most important thing to observe is the relationship between FlowerBouquet and FlowerBouquetDecorator. We have two types of relationships:

* Inheritance by subclassing FlowerBouquetDecorator from FlowerBouquet in order to have the correct type.
* Composition by composing FlowerBouquetDecorator with FlowerBouquet in order to add new behavior.

Let’s now look at how our classes map to the participants of the decorator pattern:

* Component (_FlowerBouquet_): Is an abstract base class that can be decorated with responsibilities dynamically.
* ConcreteComponent(_RoseBouquet_ and _OrchidBouquet_): Are concrete classes that extends Component to represent objects to which additional responsibilities can be attached.
* Decorator (_FlowerBouquetDecorator_): Is an abstract class that extends Component and acts as the base class for concrete decorator classes.
* ConcreteDecorator (_PapperWrapper_, _RibbonBow_, and _Glitter_): Are concrete classes that extends Decorator to decorate Components with responsibilities.

## 2. Proxy Pattern
“Provide a surrogate or placeholder for another object to control access to it.”

The Proxy pattern uses a proxy (surrogate) object “in place of” another object. The objective of a proxy object is to control the creation of and access to the real object it represents. A common use of a proxy is to defer the cost of instantiating of an object (that is expensive to create) until it is actually needed by clients.

Consider a report viewer application that generates and displays sales reports. When the application starts, it displays a UI where users can specify the format and amount of data to display in a report. Users can also specify the type of report to generate, such as a daily sales report, a complex sales forecast report for the next quarter, and on. The application has a report generator object, a resource consuming (expensive) object that gathers report data from various sources, analyzes them, formats them, and sends it to the UI for display. In the report viewer application, it is not necessary to create the report generator object when the application loads. We want the UI to be light and start up quickly.

It’s only when a user clicks on the Generate Report button on the UI we will need to instantiate the report generator object and ask it to create the report. By applying the Proxy pattern, we can create a proxy with the same interface as the real report generator object The UI keeps interacting with the proxy. It is only when the UI asks the proxy to generate a report, the proxy will instantiate the real report generator object. Such proxy is called virtual proxy – It creates expensive objects on demand.

Some other types of proxies are:

* Protection proxy: Controls access to the real object. As an example, in the report viewer application, a report generator object generates sensitive reports that a protection proxy allows access to only users with the Manager role.
* Remote proxy: Represents an object running on a remote JVM. Java RMI and Jini used to create distributed applications in Java uses remote proxies, which are called stubs. Pre-Java EE 6 remote proxies were used by JAX-RPC Web services.
* Smart reference proxy: Performs additional actions on the real object, such as maintaining reference counts to a real object so that the real object can be freed when no more references exist. It can also load and cache a persistent object in memory when first referenced or lock a real object to ensure that no other objects can change it.


### Participants of the Proxy Pattern
Continuing with the report viewer example, let’s start with a _ReportGenerator_ interface and a _ReportGeneratorImpl_ class that implements the interface. _ReportGeneratorImpl_ objects generate complex reports for clients and are expensive to create. The proxy is a _ReportGeneratorImplProxy_ class that clients interact with. The _ReportGeneratorImplProxy_ class also implements the _ReportGenerator_ interface.

With the basic class structure of the application set up, we can relate them with the participants of the Proxy pattern as:

* **Subject (ReportGenerator)**: Is an interface for both the real object and its proxy. The Subject enables the proxy to be used anywhere the real object is expected.
* **RealSubject (ReportGeneratorImpl)**: The real object that is expensive to create, requires protection, or running on a remote JVM. RealSubject implements Subject and we create proxy of it.
* **Proxy (ReportGeneratorImplProxy)**: Implements Subject and maintains a reference to RealSubject.