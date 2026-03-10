# The Proxy Pattern — Overview

This document provides a high-level overview of the **Proxy** design pattern and describes three separate codebases that each demonstrate one of its three major variants: **Protection Proxy**, **Virtual Proxy**, and **Remote Proxy**. Each variant solves a different problem but shares the same core idea — a proxy object stands in front of a real object and controls access to it, while implementing the same interface so the client never needs to know the difference.

---

## What Is the Proxy Pattern?

The **Proxy Pattern** is a structural design pattern in which a **proxy object** acts as a substitute or placeholder for a **real subject**. The proxy and the real subject implement the same interface, making them interchangeable from the client's point of view. The proxy intercepts calls intended for the real subject and adds behavior around them — such as access control, lazy initialization, or network communication — without the client needing to know or care.

### Core Structure

```mermaid
classDiagram
    class Subject {
        <<Interface>>
        +operation()
    }
    class RealSubject {
        +operation()
    }
    class Proxy {
        -RealSubject realSubject
        +operation()
    }
    class Client {
        +doWork()
    }

    Subject <|.. RealSubject
    Subject <|.. Proxy
    Proxy --> RealSubject
    Client ..> Subject
```

- **Subject**: The shared interface implemented by both the real object and the proxy.
- **RealSubject**: The actual object containing the business logic the client ultimately wants.
- **Proxy**: Implements the same interface, holds a reference to the real subject, and intercepts calls.
- **Client**: Talks only to the `Subject` interface — it never knows whether it has a proxy or the real thing.

---

## The Three Proxy Variants

### 1. Protection Proxy
**Codebase:** Guild Management System

A **Protection Proxy** controls *who* can call a method on the real subject. It sits in front of the real object and enforces access rules based on the identity or role of the caller before deciding whether to forward the call.

- **Real Subject:** `GuildImpl` — contains all guild operations with no security logic.
- **Proxy:** A Java **dynamic proxy** generated at runtime via `Proxy.newProxyInstance()`, backed by `GuildInvocationHandler`.
- **Problem solved:** Different users (owner, member, guest) need different levels of access to the same guild object. Without the proxy, access control would have to be scattered throughout `GuildImpl` or duplicated in every caller.
- **Key mechanism:** `GuildInvocationHandler.invoke()` intercepts every method call, checks the `actorId` against the required role for that method, and either forwards the call or throws `IllegalAccessException`.
- **One proxy per actor** — each user gets their own proxy instance carrying their identity.

```
Guest  ──► GuildInvocationHandler ──► ✗  (addMember blocked)
Member ──► GuildInvocationHandler ──► ✓  (addMember allowed) ──► GuildImpl
Owner  ──► GuildInvocationHandler ──► ✓  (all operations)   ──► GuildImpl
```

> 📄 See `README.md` in the Protection Proxy directory for full documentation.

---

### 2. Virtual Proxy
**Codebase:** Game Map Loading System

A **Virtual Proxy** controls *when* the real subject is created. It defers the construction of an expensive object until it is genuinely needed, serving a lightweight placeholder in the meantime.

- **Real Subject:** `BigMap` — a heavy object that simulates a 2-second level load on construction.
- **Proxy:** `MapProxy` — created instantly, stores only the level name, and lazily initializes `BigMap` on the first `render()` call via a background thread.
- **Problem solved:** The game should not freeze during startup waiting for a map to load. The player may navigate to other screens before ever needing the map, making early loading wasteful.
- **Key mechanism:** `MapProxy.render()` checks if `realMap == null` — if so, it shows a placeholder and spawns a background thread to load `BigMap`; if not, it delegates directly. `volatile` fields ensure safe cross-thread visibility.

```
First render()  ──► realMap == null ──► show placeholder + start background load
                                              ↓
                                        BigMap loads in background (2s)
                                              ↓
Second render() ──► realMap != null ──► delegate to BigMap.render()
```

> 📄 See `README.md` in the Virtual Proxy directory for full documentation.

---

### 3. Remote Proxy
**Codebase:** Player Inventory System

A **Remote Proxy** represents an object that lives in a *different process or machine*. It provides a local interface to a remote service, hiding all network communication from the client.

- **Real Subject:** `InventoryImpl` — runs in the server JVM, manages player inventory data, exposed via Java RMI.
- **Proxy:** The **RMI stub** generated automatically at runtime — it implements `InventoryRemote` and lives in the client JVM.
- **Problem solved:** The inventory service must be accessible from a separate client process. Without the proxy, the client would need to manually handle sockets, serialization, and network errors.
- **Key mechanism:** `Naming.lookup()` returns the RMI stub — the remote proxy. Every call on it is automatically serialized, sent over the network to the server, executed on `InventoryImpl`, and the result is marshaled back. The client code is identical to calling a local object.

```
Client JVM                            Server JVM
InventoryClient
    │
    ▼
RMIStub (remote proxy)  ──network──►  InventoryImpl
    ◄────────────────────────────────  (executes + returns result)
```

> 📄 See `README.md` in the Remote Proxy directory for full documentation.

---

## Side-by-Side Comparison

| Property               | Protection Proxy                          | Virtual Proxy                              | Remote Proxy                              |
|------------------------|-------------------------------------------|--------------------------------------------|-------------------------------------------|
| **Purpose**            | Control *who* can access the real object  | Control *when* the real object is created  | Represent an object in another process    |
| **Real subject lives** | Same JVM, same thread                     | Same JVM, background thread                | Separate server JVM                       |
| **Proxy creation**     | Runtime dynamic proxy (`Proxy.newProxyInstance`) | Hand-coded proxy class (`MapProxy`)   | Runtime RMI stub (generated by RMI)       |
| **Added behavior**     | Role-based access checks                  | Lazy initialization + placeholder display  | Network serialization and communication   |
| **Client impact**      | None — same interface                     | None — same interface                      | Must handle `RemoteException`             |
| **Codebase**           | Guild Management System                   | Game Map Loading System                    | Player Inventory System                   |

---

## What All Three Share

Despite solving different problems, all three variants follow the same structural rules:

- The proxy and the real subject implement the **same interface** (`Guild`, `GameMap`, `InventoryRemote`).
- The **client only depends on the interface** — it never references the real subject class directly.
- The proxy **holds a reference to the real subject** and forwards calls to it when appropriate.
- The **added behavior** (access control, lazy loading, network transport) is entirely encapsulated in the proxy, leaving the real subject clean.

---

## Summary

- The **Protection Proxy** (Guild System) uses a Java dynamic proxy and a single `InvocationHandler` to enforce per-user, per-method access rules without touching `GuildImpl`.
- The **Virtual Proxy** (Map System) uses a hand-coded `MapProxy` to defer the expensive 2-second `BigMap` construction until render time, loading it asynchronously on a background thread.
- The **Remote Proxy** (Inventory System) uses Java RMI to make a server-side `InventoryImpl` callable from a client JVM through a transparent stub, with all network complexity hidden from the client.
- Together, these three variants illustrate how the Proxy pattern can be applied at three different layers of a system: **security**, **performance**, and **distribution**.