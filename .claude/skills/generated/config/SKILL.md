---
name: config
description: "Skill for the Config area of Java. 6 symbols across 2 files."
---

# Config

6 symbols | 2 files | Cohesion: 100%

## When to Use

- Working with code in `my-blog/`
- Understanding how JwtAuthenticationTokenFilter, authenticationEntryPoint, accessDeniedHandler work
- Modifying config-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java` | authenticationEntryPoint, accessDeniedHandler, securityContextRepository, securityFilterChain, jwtAuthenticationTokenFilter |
| `my-blog/src/main/java/cn/itFang/filter/JwtAuthenticationTokenFilter.java` | JwtAuthenticationTokenFilter |

## Entry Points

Start here when exploring this area:

- **`JwtAuthenticationTokenFilter`** (Class) — `my-blog/src/main/java/cn/itFang/filter/JwtAuthenticationTokenFilter.java:23`
- **`authenticationEntryPoint`** (Method) — `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java:46`
- **`accessDeniedHandler`** (Method) — `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java:59`
- **`securityContextRepository`** (Method) — `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java:75`
- **`securityFilterChain`** (Method) — `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java:91`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `JwtAuthenticationTokenFilter` | Class | `my-blog/src/main/java/cn/itFang/filter/JwtAuthenticationTokenFilter.java` | 23 |
| `authenticationEntryPoint` | Method | `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java` | 46 |
| `accessDeniedHandler` | Method | `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java` | 59 |
| `securityContextRepository` | Method | `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java` | 75 |
| `securityFilterChain` | Method | `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java` | 91 |
| `jwtAuthenticationTokenFilter` | Method | `my-blog/src/main/java/cn/itFang/config/SecurityConfig.java` | 83 |

## How to Explore

1. `context({name: "JwtAuthenticationTokenFilter"})` — see callers and callees
2. `query({query: "config"})` — find related execution flows
3. Read key files listed above for implementation details
