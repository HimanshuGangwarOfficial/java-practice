## JVM (Java Virtual Machine)
🔸 **What it is:**
The JVM is the engine that runs Java programs. It interprets compiled Java bytecode (.class files) and executes it on the host machine.

**🔸 Responsibilities:**
1. Loads, verifies, and executes bytecode
2. But it doesn’t include the standard Java libraries or supporting tools.
3. Think of it like an engine without fuel or road rules — powerful, but not functional alone.
4. Handles memory management (Garbage Collection)
5. Ensures platform independence — “Write Once, Run Anywhere”
6. Handles security and multithreading

🔸 Key point:
1. It does not understand .java files, only .class (bytecode) files.


## JRE (Java Runtime Environment)
🔸 What it is:
The JRE provides everything needed to run Java applications, but not to develop them.

🔸 Contains:
1. JVM
2. Core Java class libraries
3. Supporting files (resources, config files)

🔸 Responsibility
1. Provides the runtime environment the JVM needs to function properly. i.e. Core Java class libraries , Supporting files (resources, config files)  

🔸 Use case:
Install this on a machine where you only want to run Java apps, not write or compile them.

## JDK (Java Development Kit)
🔸 What it is:
The JDK is a complete toolkit for Java development. It includes everything from the JRE plus tools to develop and compile Java code.

🔸 Contains:
1. JRE
2. JVM
3. Compiler (javac)
4. Debugger (jdb)
5. Other dev tools (e.g., jar, javadoc)

🔸 Use case:
Install the JDK when you want to write, compile, and debug Java programs.

