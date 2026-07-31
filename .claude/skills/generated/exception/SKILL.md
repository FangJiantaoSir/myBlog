---
name: exception
description: "Skill for the Exception area of Java. 3 symbols across 2 files."
---

# Exception

3 symbols | 2 files | Cohesion: 100%

## When to Use

- Working with code in `moudle/`
- Understanding how build, build, businessExceptionHandler work
- Modifying exception-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `moudle/src/main/java/common/Result.java` | build, build |
| `moudle/src/main/java/common/exception/GlobalExceptionHandler.java` | businessExceptionHandler |

## Entry Points

Start here when exploring this area:

- **`build`** (Method) — `moudle/src/main/java/common/Result.java:26`
- **`build`** (Method) — `moudle/src/main/java/common/Result.java:34`
- **`businessExceptionHandler`** (Method) — `moudle/src/main/java/common/exception/GlobalExceptionHandler.java:36`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `build` | Method | `moudle/src/main/java/common/Result.java` | 26 |
| `build` | Method | `moudle/src/main/java/common/Result.java` | 34 |
| `businessExceptionHandler` | Method | `moudle/src/main/java/common/exception/GlobalExceptionHandler.java` | 36 |

## Execution Flows

| Flow | Type | Steps |
|------|------|-------|
| `BusinessExceptionHandler → Result` | intra_community | 3 |
| `Build → Result` | intra_community | 3 |

## How to Explore

1. `context({name: "build"})` — see callers and callees
2. `query({query: "exception"})` — find related execution flows
3. Read key files listed above for implementation details
