* **HashMap**: is a fast, unordered key-value store; use it when you don’t care about the order of entries and want the best performance.
* **LinkedHashMap**: maintains insertion or access order; ideal when you need predictable iteration order or are building LRU caches.
* **TreeMap**: keeps keys sorted using a red-black tree; use it when you need natural or custom ordering of keys.
* All three allow null values, but only HashMap and LinkedHashMap allow one null key; TreeMap does not allow null keys.
* None of them are thread-safe for concurrent use; wrap them with Collections.synchronizedMap() or use ConcurrentHashMap if needed.