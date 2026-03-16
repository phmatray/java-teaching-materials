# Java Teaching Materials

A collection of Java exercises covering core OOP concepts.

## Exercises

| Folder | Topic |
|--------|-------|
| `TP-Exceptions` | Custom exceptions (mine types) |
| `TP-Hierarchy` | Class hierarchies, decorators, strategy pattern (loggers, encryption, notifications) |
| `TP-Iterable` | Implementing `Iterable` (running sets) |
| `TP-Iterable-Goudji` | `Iterable` variant with generators |
| `TP-Iterable-prepa` | `Iterable` with ascending/descending/even iterators |

## Build

Each exercise is a standalone Maven project:

```bash
cd TP-Exceptions
mvn compile exec:java
```
