# Design Patterns — Java Game Examples

This project contains Java implementations of classic **Gang of Four (GoF)** design patterns, each demonstrated through a practical game-based example. Every pattern lives in its own directory with its source files and a dedicated README.

---

## What Is a Design Pattern?

A design pattern is a reusable solution to a commonly occurring problem in software design. They are not finished code — they are templates that guide how to structure your classes and objects to solve a specific type of problem cleanly and maintainably.

---

## Patterns Implemented

### Creational Patterns
> Deal with how objects are created.

| Pattern | Directory | One-Line Definition |
|---------|-----------|---------------------|
| **Singleton** | `Singleton/` | Ensures a class has only one instance and provides a global access point to it. |
| **Factory Method & Abstract Factory** | `Factory/` | Defines an interface for creating objects, letting subclasses decide which class to instantiate. |

---

### Structural Patterns
> Deal with how classes and objects are composed.

| Pattern | Directory | One-Line Definition |
|---------|-----------|---------------------|
| **Adapter** | `Adapter/` | Converts one interface into another that the client expects, allowing incompatible classes to work together. |
| **Decorator** | `Decorator/` | Wraps an object to add new behavior dynamically without changing its class. |
| **Facade** | `Facade/` | Provides a simplified interface to a complex set of subsystems. |
| **Proxy** | `Proxy/` | Provides a surrogate object that controls access to another object. |
| ↳ Protection Proxy | `Proxy/ProtectionProxy/` | Controls *who* can access the real object based on permissions. |
| ↳ Virtual Proxy | `Proxy/VirtualProxy/` | Controls *when* the real object is created by deferring its initialization. |
| ↳ Remote Proxy | `Proxy/RemoteProxy/` | Represents an object that lives in a different process or machine. |

---

### Behavioral Patterns
> Deal with how objects communicate and share responsibility.

| Pattern | Directory | One-Line Definition |
|---------|-----------|---------------------|
| **Command** | `Command/` | Encapsulates a request as an object, allowing actions to be stored, queued, or undone. |
| **Iterator** | `Iterator/` | Provides a standard way to traverse a collection without exposing its internal structure. |
| **Observer** | `Observer/` | Lets objects automatically notify and update dependents when their state changes. |
| **State** | `State/` | Allows an object to change its behavior when its internal state changes. |
| **Strategy** | `Strategy/` | Defines a family of algorithms and makes them interchangeable at runtime. |
| **Template Method** | `TemplateMethod/` | Defines the skeleton of an algorithm in a base class and lets subclasses fill in the steps. |
| **Composite** | `Composite/` | Lets you treat individual objects and groups of objects uniformly through a shared interface. |

---

## Project Structure

```
DesignPatterns/
│
├── Adapter/
├── Command/
├── Composite/
├── Decorator/
├── Factory/
├── Facade/
├── Iterator/
├── Observer/
├── Proxy/
│   ├── ProtectionProxy/
│   ├── VirtualProxy/
│   └── RemoteProxy/
├── Singleton/
├── State/
├── Strategy/
└── TemplateMethod/
```

Each directory contains:
- The Java source files for that pattern
- A `README.md` with a full explanation, UML class diagram, data flow diagram, and summary

---

## Summary

| Category | Patterns |
|----------|----------|
| Creational | Singleton, Factory Method, Abstract Factory |
| Structural | Adapter, Decorator, Facade, Proxy |
| Behavioral | Command, Composite, Iterator, Observer, State, Strategy, Template Method |