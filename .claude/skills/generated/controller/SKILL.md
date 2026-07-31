---
name: controller
description: "Skill for the Controller area of Java. 21 symbols across 15 files."
---

# Controller

21 symbols | 15 files | Cohesion: 100%

## When to Use

- Working with code in `my-blog/`
- Understanding how getCategoryList, getCategoryList, getCategoryList work
- Modifying controller-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `my-blog/src/main/java/cn/itFang/controller/IndexController.java` | getValidateCode, deleteValidateCode |
| `my-blog/src/main/java/cn/itFang/service/ValidatorCodeService.java` | getValidateCode, deleteValidateCode |
| `my-blog/src/main/java/cn/itFang/service/impl/ValidatorCodeServiceImpl.java` | getValidateCode, deleteValidateCode |
| `my-blog/src/main/java/cn/itFang/controller/SiteController.java` | getSiteInfo, getSiteStats |
| `my-blog/src/main/java/cn/itFang/service/SiteService.java` | getSiteInfo, getSiteStats |
| `my-blog/src/main/java/cn/itFang/service/impl/SiteServiceImpl.java` | getSiteInfo, getSiteStats |
| `my-blog/src/main/java/cn/itFang/controller/CategoryController.java` | getCategoryList |
| `my-blog/src/main/java/cn/itFang/service/CategoryService.java` | getCategoryList |
| `my-blog/src/main/java/cn/itFang/service/impl/CategoryServiceImpl.java` | getCategoryList |
| `my-blog/src/main/java/cn/itFang/controller/CommentController.java` | getCommentsByPostId |

## Entry Points

Start here when exploring this area:

- **`getCategoryList`** (Method) — `my-blog/src/main/java/cn/itFang/controller/CategoryController.java:22`
- **`getCategoryList`** (Method) — `my-blog/src/main/java/cn/itFang/service/CategoryService.java:7`
- **`getCategoryList`** (Method) — `my-blog/src/main/java/cn/itFang/service/impl/CategoryServiceImpl.java:16`
- **`getCommentsByPostId`** (Method) — `my-blog/src/main/java/cn/itFang/controller/CommentController.java:23`
- **`getCommentsByPostId`** (Method) — `my-blog/src/main/java/cn/itFang/service/CommentService.java:7`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `getCategoryList` | Method | `my-blog/src/main/java/cn/itFang/controller/CategoryController.java` | 22 |
| `getCategoryList` | Method | `my-blog/src/main/java/cn/itFang/service/CategoryService.java` | 7 |
| `getCategoryList` | Method | `my-blog/src/main/java/cn/itFang/service/impl/CategoryServiceImpl.java` | 16 |
| `getCommentsByPostId` | Method | `my-blog/src/main/java/cn/itFang/controller/CommentController.java` | 23 |
| `getCommentsByPostId` | Method | `my-blog/src/main/java/cn/itFang/service/CommentService.java` | 7 |
| `getCommentsByPostId` | Method | `my-blog/src/main/java/cn/itFang/service/impl/CommentServiceImpl.java` | 16 |
| `getValidateCode` | Method | `my-blog/src/main/java/cn/itFang/controller/IndexController.java` | 116 |
| `getValidateCode` | Method | `my-blog/src/main/java/cn/itFang/service/ValidatorCodeService.java` | 6 |
| `getValidateCode` | Method | `my-blog/src/main/java/cn/itFang/service/impl/ValidatorCodeServiceImpl.java` | 18 |
| `deleteValidateCode` | Method | `my-blog/src/main/java/cn/itFang/controller/IndexController.java` | 123 |
| `deleteValidateCode` | Method | `my-blog/src/main/java/cn/itFang/service/ValidatorCodeService.java` | 8 |
| `deleteValidateCode` | Method | `my-blog/src/main/java/cn/itFang/service/impl/ValidatorCodeServiceImpl.java` | 30 |
| `getSiteInfo` | Method | `my-blog/src/main/java/cn/itFang/controller/SiteController.java` | 23 |
| `getSiteInfo` | Method | `my-blog/src/main/java/cn/itFang/service/SiteService.java` | 6 |
| `getSiteInfo` | Method | `my-blog/src/main/java/cn/itFang/service/impl/SiteServiceImpl.java` | 15 |
| `getSiteStats` | Method | `my-blog/src/main/java/cn/itFang/controller/SiteController.java` | 29 |
| `getSiteStats` | Method | `my-blog/src/main/java/cn/itFang/service/SiteService.java` | 8 |
| `getSiteStats` | Method | `my-blog/src/main/java/cn/itFang/service/impl/SiteServiceImpl.java` | 30 |
| `getTagList` | Method | `my-blog/src/main/java/cn/itFang/controller/TagController.java` | 22 |
| `getTagList` | Method | `my-blog/src/main/java/cn/itFang/service/TagService.java` | 7 |

## Execution Flows

| Flow | Type | Steps |
|------|------|-------|
| `GetValidateCode → ValidateCodeVo` | intra_community | 3 |

## How to Explore

1. `context({name: "getCategoryList"})` — see callers and callees
2. `query({query: "controller"})` — find related execution flows
3. Read key files listed above for implementation details
