Reference: https://www.geeksforgeeks.org/java/string-vs-stringbuilder-vs-stringbuffer-in-java/

**String**: Immutable, meaning its value cannot be changed once created. It is thread-safe but less memory-efficient.
**StringBuilder**: Mutable, not thread-safe, and more memory-efficient compared to String. Best used for single-threaded operations.
**StringBuffer**: Mutable and thread-safe due to synchronization, but less efficient than StringBuilder in terms of performance.