---
name: util
description: "Skill for the Util area of Java. 13 symbols across 8 files."
---

# Util

13 symbols | 8 files | Cohesion: 93%

## When to Use

- Working with code in `my-blog/`
- Understanding how LoginVo, login, refreshToken work
- Modifying util-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `my-blog/src/main/java/cn/itFang/util/JwtUtils.java` | getSignKey, createAccessToken, createRefreshToken, parseJWT |
| `my-blog/src/main/java/cn/itFang/controller/IndexController.java` | login, refreshToken |
| `my-blog/src/main/java/cn/itFang/util/AuthContextUtil.java` | set, remove |
| `moudle/src/main/java/vo/LoginVo.java` | LoginVo |
| `my-blog/src/main/java/cn/itFang/service/AdminUserService.java` | checkCaptcha |
| `my-blog/src/main/java/cn/itFang/service/impl/AdminUserServiceImpl.java` | checkCaptcha |
| `my-blog/src/main/java/cn/itFang/filter/JwtAuthenticationTokenFilter.java` | doFilterInternal |
| `my-blog/src/main/java/cn/itFang/pojo/LoginUser.java` | getAuthorities |

## Entry Points

Start here when exploring this area:

- **`LoginVo`** (Class) — `moudle/src/main/java/vo/LoginVo.java:5`
- **`login`** (Method) — `my-blog/src/main/java/cn/itFang/controller/IndexController.java:40`
- **`refreshToken`** (Method) — `my-blog/src/main/java/cn/itFang/controller/IndexController.java:79`
- **`checkCaptcha`** (Method) — `my-blog/src/main/java/cn/itFang/service/AdminUserService.java:6`
- **`checkCaptcha`** (Method) — `my-blog/src/main/java/cn/itFang/service/impl/AdminUserServiceImpl.java:22`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `LoginVo` | Class | `moudle/src/main/java/vo/LoginVo.java` | 5 |
| `login` | Method | `my-blog/src/main/java/cn/itFang/controller/IndexController.java` | 40 |
| `refreshToken` | Method | `my-blog/src/main/java/cn/itFang/controller/IndexController.java` | 79 |
| `checkCaptcha` | Method | `my-blog/src/main/java/cn/itFang/service/AdminUserService.java` | 6 |
| `checkCaptcha` | Method | `my-blog/src/main/java/cn/itFang/service/impl/AdminUserServiceImpl.java` | 22 |
| `getSignKey` | Method | `my-blog/src/main/java/cn/itFang/util/JwtUtils.java` | 21 |
| `createAccessToken` | Method | `my-blog/src/main/java/cn/itFang/util/JwtUtils.java` | 28 |
| `createRefreshToken` | Method | `my-blog/src/main/java/cn/itFang/util/JwtUtils.java` | 39 |
| `parseJWT` | Method | `my-blog/src/main/java/cn/itFang/util/JwtUtils.java` | 50 |
| `doFilterInternal` | Method | `my-blog/src/main/java/cn/itFang/filter/JwtAuthenticationTokenFilter.java` | 31 |
| `getAuthorities` | Method | `my-blog/src/main/java/cn/itFang/pojo/LoginUser.java` | 30 |
| `set` | Method | `my-blog/src/main/java/cn/itFang/util/AuthContextUtil.java` | 8 |
| `remove` | Method | `my-blog/src/main/java/cn/itFang/util/AuthContextUtil.java` | 16 |

## Execution Flows

| Flow | Type | Steps |
|------|------|-------|
| `Login → BusinessException` | intra_community | 3 |
| `Login → GetSignKey` | intra_community | 3 |
| `RefreshToken → GetSignKey` | intra_community | 3 |
| `DoFilterInternal → GetSignKey` | cross_community | 3 |

## How to Explore

1. `context({name: "LoginVo"})` — see callers and callees
2. `query({query: "util"})` — find related execution flows
3. Read key files listed above for implementation details
