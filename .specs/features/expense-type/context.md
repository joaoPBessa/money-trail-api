# Expense Type Context

**Gathered:** 2026-11-30
**Spec:** `.specs/features/expense-type/spec.md`
**Status:** Ready for design

---

## Feature Boundary

A CRUD REST API for "expense types" (`tipos de despesa`): a simple domain/lookup table with
`title`, an optional `description` and a `color` (hex code), fully manageable (create, list, get,
update, delete) like `revenue-type` and `distribution-method`. No monetary value, date, or link to
another entity - the user confirmed the entity is exactly these fields, renamed from "despesa" to
"tipo de despesa" once the category/lookup nature was confirmed.

---

## Implementation Decisions

### Entity naming

- User's initial wording ("despesas" with only id/title/description/color, no amount or date)
  matched the lookup-table shape of `revenue-type`/`distribution-method`, not a transaction. Asked
  for confirmation; user renamed it to "tipo de despesas" (expense type).
- Entity: `ExpenseType`. Table: `expense_types`. Endpoint: `/api/expense-types`.

### Title

- Required, max 100 characters after trim (same bound as `revenue_types.name`).
- Unique, case-insensitive, trimmed - same rule as `revenue_types.name` /
  `distribution_methods.title`. Duplicate on create/update returns `409 Conflict`; a `PUT` keeping
  the record's own current title is not a conflict with itself.

### Description

- Optional (nullable/omittable). When present, max 500 characters after trim (user-specified
  bound). Blank string is normalized the same way title is (trim); an empty-after-trim description
  is treated as absent (stored as `null`), avoiding a meaningless `""` vs `null` distinction.

### Color

- Required. Format: `#` followed by exactly 6 hexadecimal digits (`0-9`, `A-F`/`a-f`), e.g.
  `#1A2B3C`. Regex: `^#[0-9A-Fa-f]{6}$`.
- Case-insensitive on input (both `#1a2b3c` and `#1A2B3C` are accepted); stored exactly as
  submitted (not normalized to a single case) - no requirement was given to normalize, and
  preserving the client's casing is the simplest behavior.
- No uniqueness constraint on color (multiple expense types may share a color).

### Seed data

- None. Unlike `revenue-type`, the user gave no fixed list of expense types to pre-seed. The table
  starts empty; clients create their own rows.

### Testing strategy

- Same two layers as `revenue-type`/`distribution-method`, both via TDD:
  1. Unit tests (service + controller, Mockito mocks, no `any()`).
  2. End-to-end acceptance suite (`@SpringBootTest`, real Postgres via the existing
     `docker-compose.yml`/CI Postgres service, real Flyway migration).

---

## Specific References

- Entity/table shape and conventions mirror `revenue_types`
  (`.specs/features/revenue-type/spec.md`, `src/main/java/com/moneytrail/api/revenuetype/`), with
  two extra fields (`description`, `color`).

---

## Deferred Ideas

None - discussion stayed within feature scope.
