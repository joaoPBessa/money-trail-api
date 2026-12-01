# Expense Type Specification

**Approved**: 2026-11-30 - user: "Aprovar e seguir"

## Problem Statement

money-trail-api users need to categorize their expenses (groceries, rent, leisure, etc.) before
expense entries can reference a category, the same way `revenue-type` categorizes income. Today
there is no such lookup table for expenses. This is a simple domain/reference entity, the third
CRUD in the app, following the same layered pattern as `distribution-method` and `revenue-type`,
with two extra fields: a free-text `description` and a `color` used to visually distinguish each
expense type (e.g. in charts).

## Goals

- [ ] A client can create, list, fetch by id, update and delete an expense type through a REST
      API.
- [ ] Each expense type has a required `title` (unique), an optional `description` (up to 500
      characters) and a required `color` (6-digit hex code).
- [ ] Invalid or duplicate input is rejected before anything is persisted.

## Out of Scope

Explicitly excluded. Documented to prevent scope creep.

| Feature | Reason |
| ------- | ------ |
| Linking an expense type to expense entries/transactions | Future feature; this spec only covers CRUD on the type itself |
| A monetary `value`/`amount` or a `date` field | User confirmed the entity is a category/lookup row (`title`, `description`, `color`), not a transaction - renamed from "despesa" to "tipo de despesa" for this reason |
| Authentication / authorization / per-user scoping | No auth system exists in the project yet (no security starter in `pom.xml`); the app is currently single-tenant - same as `revenue-type` |
| Soft delete / history of removed types | Hard delete chosen, same as `distribution-method`/`revenue-type` |
| Pagination on the list endpoint | Expected dataset is a handful of types; add later if it grows |
| Pre-seeded default expense types | User gave no fixed list this time (unlike `revenue-type`'s 6 seeded values); table starts empty |
| Color uniqueness | Multiple expense types may share the same color |

---

## Assumptions & Open Questions

Every ambiguity is resolved or recorded here - nothing is left silently unclear.

| Assumption / decision | Chosen default | Rationale | Confirmed? |
| --- | --- | --- | --- |
| Entity/endpoint naming | `ExpenseType` entity, `expense_types` table, `/api/expense-types` endpoint | User renamed "despesa" to "tipo de despesa" once the lookup/category nature was confirmed (discuss) | y |
| Title length & uniqueness | Required, max 100 chars after trim; unique, case-insensitive, trimmed (`UNIQUE` index on `lower(title)`); duplicate -> `409 Conflict` | User decision during discuss | y |
| Description | Optional; when present, max 500 chars after trim; omitted, null, or blank-after-trim is stored as `null` | User decision during discuss (optional) + 500-char bound from the original request; null-normalization avoids a meaningless `""` vs `null` split | y |
| Color format | Required; `^#[0-9A-Fa-f]{6}$` (leading `#`, exactly 6 hex digits); accepted case-insensitively, stored exactly as submitted | User decision during discuss | y |
| Seed data | None - table starts empty | User gave no seed list this time, unlike `revenue-type` | y |
| Testing strategy | Unit tests (service + controller, mocked) **and** an end-to-end acceptance-test suite (`@SpringBootTest`, real Postgres, real Flyway migration) | Same convention established by `distribution-method`/`revenue-type` | y |
| User / tenant scoping | None - table has no `user_id` column, entity is global | No auth infrastructure exists in the codebase yet (fact, not a product guess), same as `revenue-type` | y |
| List ordering | Ordered by `created_at` ascending | Deterministic default absent any requested sort/filter, consistent with prior features | y |
| Validation error shape | Field-level failures (blank/too-long title, too-long description, malformed color) use Spring's default `@Valid` 400 response; business-rule failures (409 duplicate, 404 not found) reuse the existing `GlobalExceptionHandler`/`ApiError` | Reuses the cross-cutting error handler already in the codebase instead of inventing a parallel shape | y |

**Open questions:** none - all resolved or logged above.

---

## User Stories

### P1: Manage Expense Types ⭐ MVP

**User Story**: As a money-trail-api user, I want to create, view, update and delete expense
types, each with a title, an optional description and a color, so that I can categorize my
expenses and later reuse these categories when registering expenses.

**Why P1**: This is the third domain entity in the app; later features (expense entries) will
reference it. There is no smaller useful slice - a type that can be created but never read,
updated or deleted is not usable.

**Acceptance Criteria** (each line is one EARS pattern):

1. WHEN a client submits `POST /api/expense-types` with a `title` that is non-blank and at most
   100 characters after trim, a `description` that is absent, `null`, or at most 500 characters
   after trim, and a `color` matching `^#[0-9A-Fa-f]{6}$`, THEN the system SHALL create the
   expense type and respond `201 Created` with the created resource and a `Location` header
   pointing to `GET /api/expense-types/{id}`.
2. IF a `POST` or `PUT` request has a missing or blank `title` THEN the system SHALL respond
   `400 Bad Request` and SHALL NOT persist any change.
3. IF a `POST` or `PUT` request has a `title` longer than 100 characters after trim THEN the
   system SHALL respond `400 Bad Request` and SHALL NOT persist any change.
4. IF a `POST` or `PUT` request has a `description` longer than 500 characters after trim THEN the
   system SHALL respond `400 Bad Request` and SHALL NOT persist any change.
5. IF a `POST` or `PUT` request has a `color` that is missing, blank, or does not match
   `^#[0-9A-Fa-f]{6}$` THEN the system SHALL respond `400 Bad Request` and SHALL NOT persist any
   change.
6. IF a `POST` request's `title` matches, case-insensitively and after trim, the title of an
   existing expense type THEN the system SHALL respond `409 Conflict` and SHALL NOT create a new
   record.
7. WHEN a client submits `GET /api/expense-types` THEN the system SHALL respond `200 OK` with a
   JSON array of all expense types ordered by `createdAt` ascending.
8. WHEN a client submits `GET /api/expense-types/{id}` for an id that exists THEN the system SHALL
   respond `200 OK` with that expense type.
9. IF a client submits `GET /api/expense-types/{id}` for an id that does not exist THEN the system
   SHALL respond `404 Not Found`.
10. WHEN a client submits `PUT /api/expense-types/{id}` for an id that exists, with a body that
    passes the checks in criteria 2-5, THEN the system SHALL update that type's `title`,
    `description` and `color` and respond `200 OK` with the updated resource.
11. IF a client submits `PUT /api/expense-types/{id}` for an id that does not exist THEN the
    system SHALL respond `404 Not Found` and SHALL NOT create a record.
12. IF a `PUT` request's `title` matches, case-insensitively and after trim, the title of a
    *different* existing expense type THEN the system SHALL respond `409 Conflict` and SHALL NOT
    update the record.
13. WHEN a client submits `DELETE /api/expense-types/{id}` for an id that exists THEN the system
    SHALL delete that expense type and respond `204 No Content`.
14. IF a client submits `DELETE /api/expense-types/{id}` for an id that does not exist THEN the
    system SHALL respond `404 Not Found`.
15. The system SHALL generate each expense type's `id` as a server-side UUID; a client-supplied
    `id` in the request body SHALL be ignored.
16. IF a `POST` or `PUT` request's `description` is absent, `null`, or blank after trim THEN the
    system SHALL store `description` as `null`.

**Independent Test**: On a fresh database, create a new expense type (e.g. title "Mercado",
description "Compras do mês", color "#FF5733") via `POST`, confirm it appears via
`GET /api/expense-types` and `GET /api/expense-types/{id}`, change its title/description/color via
`PUT`, confirm the change via `GET`, then `DELETE` it and confirm a subsequent `GET` returns `404`.
Also create one with no `description` and confirm it is returned as `null`.

---

## Edge Cases

- IF the same title is submitted with different casing (`"Mercado"` vs `"MERCADO"`) or surrounding
  whitespace (`" Mercado "`) THEN the system SHALL treat them as the same title for the uniqueness
  check (AC 6, AC 12).
- IF a `PUT` request submits the type's own current title unchanged THEN the system SHALL accept
  it (not a conflict with itself).
- IF `title` is exactly 100 characters after trim THEN the system SHALL accept it (boundary of the
  valid range); 101 characters SHALL be rejected (AC 3).
- IF `description` is exactly 500 characters after trim THEN the system SHALL accept it (boundary
  of the valid range); 501 characters SHALL be rejected (AC 4).
- IF `description` is an empty string `""` or whitespace-only (e.g. `"   "`) THEN the system SHALL
  treat it the same as an absent/`null` description (AC 16).
- IF `color` is submitted in lowercase (`"#ff5733"`), uppercase (`"#FF5733"`) or mixed case THEN
  the system SHALL accept it and store it exactly as submitted (no case normalization).
- IF `color` is missing its leading `#` (e.g. `"FF5733"`), uses a 3-digit shorthand
  (e.g. `"#F53"`), has fewer/more than 6 digits, or contains a non-hex character
  (e.g. `"#FF57ZZ"`) THEN the system SHALL respond `400 Bad Request` (AC 5).

---

## Requirement Traceability

| Requirement ID | Story | Acceptance Criteria | Phase | Status |
| --- | --- | --- | --- | ------- |
| EXT-01 | P1: Manage Expense Types | Create (AC 1-6, 15, 16) | Tasks | Pending |
| EXT-02 | P1: Manage Expense Types | List (AC 7) | Tasks | Pending |
| EXT-03 | P1: Manage Expense Types | Get by id (AC 8-9) | Tasks | Pending |
| EXT-04 | P1: Manage Expense Types | Update (AC 2-5, 10-12, 16) | Tasks | Pending |
| EXT-05 | P1: Manage Expense Types | Delete (AC 13-14) | Tasks | Pending |

**ID format:** `EXT-NN`

**Status values:** Pending → In Design → In Tasks → Implementing → Verified

**Coverage:** 16 total ACs, 0 mapped to tasks yet, 0 unmapped.

---

## Sources

- User request in this session (chat, 2026-11-30): "preciso de um crud para as despesas. As
  despesas terão um ID, um titulo, um campo para descrição com 500 caracteres e um campo para
  indicar a cor, no campo da cor será armazenado o codigo hexadecimal da cor referente aquela
  despesa" - settles the entity's fields (title, description up to 500 chars, hex color).
- Discuss answers in this session (2026-11-30): title length/uniqueness, description
  optionality, color format, and the "tipo de despesa" rename - settle the four product decisions
  above.
- `.specs/features/revenue-type/spec.md` and its implementation - precedent for the layered
  pattern (entity/repository/service/controller/exception/`GlobalExceptionHandler`) this feature
  reuses, including title uniqueness and testing strategy.

---

## Success Criteria

How we know the feature is successful:

- [ ] A client can create, list, fetch, update and delete an expense type via the 5 documented
      endpoints, exactly as described in AC 1-15.
- [ ] Invalid input (missing/blank title, title over 100 chars, description over 500 chars,
      malformed color) is rejected with `400` and nothing is persisted.
- [ ] A duplicate title (case-insensitive, trim-insensitive) is rejected with `409` on both create
      and update.
- [ ] An absent/blank description is always returned as `null`, never `""`.
- [ ] Every acceptance criterion has a unit test (mock verifications use explicit arguments or
      argument captors - never `any()`) **and** is exercised by the end-to-end acceptance suite
      against a real database.
