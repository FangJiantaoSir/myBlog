---
name: mapper
description: "Skill for the Mapper area of Java. 6 symbols across 5 files."
---

# Mapper

6 symbols | 5 files | Cohesion: 100%

## When to Use

- Working with code in `my-blog/`
- Understanding how findPermsByRoleId, selectUserInfoByUsername, findRoleIdByUserId work
- Modifying mapper-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `my-blog/src/main/java/cn/itFang/mapper/SysUserMapper.java` | selectUserInfoByUsername, findByKeyword |
| `my-blog/src/main/java/cn/itFang/mapper/SysRoleMenuMapper.java` | findPermsByRoleId |
| `my-blog/src/main/java/cn/itFang/mapper/SysUserRoleMapper.java` | findRoleIdByUserId |
| `my-blog/src/main/java/cn/itFang/service/impl/Token/UserDetailsImpl.java` | loadUserByUsername |
| `my-blog/src/test/java/cn/itFang/MyBlogApplicationTests.java` | contextLoads |

## Entry Points

Start here when exploring this area:

- **`findPermsByRoleId`** (Method) — `my-blog/src/main/java/cn/itFang/mapper/SysRoleMenuMapper.java:10`
- **`selectUserInfoByUsername`** (Method) — `my-blog/src/main/java/cn/itFang/mapper/SysUserMapper.java:12`
- **`findRoleIdByUserId`** (Method) — `my-blog/src/main/java/cn/itFang/mapper/SysUserRoleMapper.java:10`
- **`loadUserByUsername`** (Method) — `my-blog/src/main/java/cn/itFang/service/impl/Token/UserDetailsImpl.java:29`
- **`findByKeyword`** (Method) — `my-blog/src/main/java/cn/itFang/mapper/SysUserMapper.java:14`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `findPermsByRoleId` | Method | `my-blog/src/main/java/cn/itFang/mapper/SysRoleMenuMapper.java` | 10 |
| `selectUserInfoByUsername` | Method | `my-blog/src/main/java/cn/itFang/mapper/SysUserMapper.java` | 12 |
| `findRoleIdByUserId` | Method | `my-blog/src/main/java/cn/itFang/mapper/SysUserRoleMapper.java` | 10 |
| `loadUserByUsername` | Method | `my-blog/src/main/java/cn/itFang/service/impl/Token/UserDetailsImpl.java` | 29 |
| `findByKeyword` | Method | `my-blog/src/main/java/cn/itFang/mapper/SysUserMapper.java` | 14 |
| `contextLoads` | Method | `my-blog/src/test/java/cn/itFang/MyBlogApplicationTests.java` | 16 |

## How to Explore

1. `context({name: "findPermsByRoleId"})` — see callers and callees
2. `query({query: "mapper"})` — find related execution flows
3. Read key files listed above for implementation details
