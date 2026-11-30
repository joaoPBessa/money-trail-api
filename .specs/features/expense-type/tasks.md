# Expense Type Tasks

## Execution Protocol (MANDATORY -- do not skip)

Implement these tasks with the `tlc-spec-driven` skill: **activate it by name and follow its
Execute flow and Critical Rules.** Do not search for skill files by filesystem path. The skill is
the source of truth for the full flow (per-task cycle, sub-agent delegation, the walk,
check_proofs, the Verifier and the screens sub-agent).

**If the skill cannot be activated, STOP and tell the user - do not proceed without it.**

Each task below follows TDD: write the task's test(s) first (red), implement the minimum to pass
(green), then gate + commit. Mock verifications use explicit arguments or `ArgumentCaptor` - never
Mockito's `any()`. The `title`/`description` trim (and description's blank-to-null normalization)
happens in the request DTO's compact constructor, **before** Bean Validation runs - this is a
lesson learned from `revenue-type`'s verification round, where trimming after validation let an
over-length raw value that trimmed to a valid length get wrongly rejected.

---

**Spec**: `.specs/features/expense-type/spec.md`
**Design**: skipped - standard layered Spring Boot CRUD (entity / repository / service /
controller), reusing the `revenue-type` pattern and its shared `GlobalExceptionHandler` /
`ApiError`. No architectural decision to record.
**Status**: Done
**Approved**: 2026-11-30 - user: "Aprovar, usar sub-agentes" (tasks)
**Build**: `./mvnw -B verify`

---

## Test Coverage Matrix

> Generated from codebase and spec - confirm before Execute. Guidelines found: none
> (no `AGENTS.md`/`CONTRIBUTING.md`/testing doc in the repo). Sampled
> `RevenueTypeServiceTest`/`RevenueTypeControllerTest` (standalone Mockito unit tests, no Spring
> context, no DB) as the existing floor, and `RevenueTypeAcceptanceTest`
> (`@SpringBootTest`, full context + real Postgres via Flyway) as the full-context precedent. Same
> two-layer-plus-acceptance convention as `revenue-type`/`distribution-method` applies here with no
> fresh discuss needed - it is now an established project pattern.

| Code Layer | Required Test Type | Coverage Expectation | Location Pattern | Run Command |
| --- | --- | --- | --- | --- |
| Service (`ExpenseTypeService`) | unit | All branches; 1:1 to spec AC 1-16 and the Edge Cases section | `src/test/java/com/moneytrail/api/expensetype/ExpenseTypeServiceTest.java` | `./mvnw -q test -Dtest=ExpenseTypeServiceTest` |
| Controller (`ExpenseTypeController`) | unit | Every endpoint: happy path + every 400/404/409 path and boundary from the spec's ACs | `src/test/java/com/moneytrail/api/expensetype/ExpenseTypeControllerTest.java` | `./mvnw -q test -Dtest=ExpenseTypeControllerTest` |
| Acceptance (full stack, HTTP → real Postgres) | acceptance (e2e) | Every AC exercised end-to-end at least once, including the color-format variants and null-description persistence, via `@SpringBootTest` + `MockMvc` (real context, real Flyway-migrated DB, same thread so `@Transactional` rolls back each test) | `src/test/java/com/moneytrail/api/expensetype/ExpenseTypeAcceptanceTest.java` | `./mvnw -q test -Dtest=ExpenseTypeAcceptanceTest` (needs Postgres reachable - `docker-compose up -d` locally, already provided by CI) |
| Repository (`ExpenseTypeRepository`) | none | Thin Spring Data derived queries (`existsByTitleIgnoreCase...`, `findAllByOrderByCreatedAtAsc`); exercised indirectly through the Service unit tests' mocked contract and directly by the acceptance suite | - | build gate only |
| Entity / migration (`ExpenseType`, `V4__create_expense_types_table.sql`) | none | Build gate only; also exercised by the acceptance suite | - | build gate only |

**Note on Repository/Entity scope:** same as `revenue-type` - the DB-level unique `lower(title)`
index is a safety net behind the Service-layer check, not separately unit-tested; the acceptance
suite exercises the real constraint end-to-end.

## Gate Check Commands

> Generated from codebase - confirm before Execute.

| Gate Level | When to Use | Command |
| --- | --- | --- |
| Quick | After a task with unit tests only (no DB needed) | `./mvnw -q test -Dtest=<TestClass>` |
| Acceptance | After T9 (needs Postgres reachable, e.g. `docker-compose up -d`) | `./mvnw -q test -Dtest=ExpenseTypeAcceptanceTest` |
| Build | After a phase completes, or for migration/entity/repository/exception/DTO tasks with no dedicated test | `./mvnw -B verify` |

---

## Execution Plan

Phases are ordered and run sequentially - each phase completes before the next begins, and tasks
within a phase execute in order.

### Phase 1: Foundation

```
T1 → T2 → T3
```

### Phase 2: Core Implementation

```
T4 → T5
T2 → T6
T3 → T7
T4 → T7
T5 → T8
T6 → T8
T7 → T8
```

### Phase 3: Acceptance

```
T8 → T9
```

---

## Task Breakdown

### T1: Create the `expense_types` migration

**What**: Add a Flyway migration creating the `expense_types` table: `id UUID PRIMARY KEY DEFAULT
gen_random_uuid()`, `title VARCHAR(100) NOT NULL`, `description VARCHAR(500)` (nullable), `color
VARCHAR(7) NOT NULL`, `created_at TIMESTAMPTZ NOT NULL DEFAULT now()`, `updated_at TIMESTAMPTZ NOT
NULL DEFAULT now()`; a unique index on `lower(title)`. No seed `INSERT`s (none requested for this
feature).
**Where**: `src/main/resources/db/migration/V4__create_expense_types_table.sql`
**Depends on**: None
**Reuses**: `V3__create_revenue_types_table.sql` for column/index conventions
**Requirement**: EXT-01, EXT-02, EXT-03, EXT-04, EXT-05 (schema)

**Done when**:

- [x] Migration file follows the `V[N]__description.sql` naming convention from the README
- [x] Table and unique index are present; `description` is nullable, every other column is `NOT
      NULL`
- [x] `./mvnw -B verify` passes (Flyway applies the migration on context load)

**Tests**: none (build gate only)
**Gate**: build

**Commit**: `feat(expense-type): add expense_types migration`

---

### T2: Create the `ExpenseType` entity

**What**: JPA entity mapping to `expense_types`: `id` (`UUID`, generated), `title`, `description`
(nullable), `color`, `createdAt`/`updatedAt` (set via `@CreationTimestamp`/`@UpdateTimestamp`,
never settable by callers).
**Where**: `src/main/java/com/moneytrail/api/expensetype/ExpenseType.java`
**Depends on**: T1
**Reuses**: `RevenueType` entity shape/annotations as a style template
**Requirement**: EXT-01, EXT-02, EXT-03, EXT-04, EXT-05 (schema), AC 15

**Done when**:

- [x] Entity maps every column from T1's migration with `ddl-auto: validate` passing (no schema
      mismatch)
- [x] `id` has no public setter the application code can call with a client-supplied value
- [x] `./mvnw -B verify` passes

**Tests**: none (build gate only)
**Gate**: build

**Commit**: `feat(expense-type): add ExpenseType entity`

---

### T3: Create `ExpenseTypeRepository`

**What**: `Repository` interface extending `JpaRepository<ExpenseType, UUID>` with
`existsByTitleIgnoreCase(String title)`, `existsByTitleIgnoreCaseAndIdNot(String title, UUID id)`,
and `findAllByOrderByCreatedAtAsc()`.
**Where**: `src/main/java/com/moneytrail/api/expensetype/ExpenseTypeRepository.java`
**Depends on**: T2
**Reuses**: Spring Data JPA derived query methods (no custom `@Query` needed), same pattern as
`RevenueTypeRepository`
**Requirement**: EXT-01 (AC 6), EXT-02 (AC 7), EXT-04 (AC 12)

**Done when**:

- [x] The three derived query methods compile against the entity from T2
- [x] `./mvnw -B verify` passes

**Tests**: none (thin Spring Data derived queries; exercised via T7's mocked-repository unit tests
and T9's acceptance suite)
**Gate**: build

**Commit**: `feat(expense-type): add ExpenseTypeRepository`

---

### T4: Create the feature's exception types

**What**: Two unchecked exceptions: `ExpenseTypeNotFoundException`,
`DuplicateExpenseTypeTitleException` - each a thin `RuntimeException` subclass with a message
constructor. No "invalid" exception is needed - the only domain-only rule is title uniqueness;
blank/length/color-format checks are pure bean validation (400 via Spring's default handling), not
a custom exception.
**Where**:
`src/main/java/com/moneytrail/api/expensetype/exception/ExpenseTypeNotFoundException.java`,
`src/main/java/com/moneytrail/api/expensetype/exception/DuplicateExpenseTypeTitleException.java`
**Depends on**: None
**Reuses**: `revenue-type`'s exception shape as a style template
**Requirement**: EXT-01 (AC 6), EXT-03 (AC 9), EXT-04 (AC 11, AC 12), EXT-05 (AC 14)

**Done when**:

- [x] Both exceptions exist with a single `String message` constructor
- [x] `./mvnw -B verify` passes

**Tests**: none (exercised by T7's service tests asserting the exception is thrown, and by T8's
controller tests asserting the HTTP mapping)
**Gate**: build

**Commit**: `feat(expense-type): add domain exception types`

---

### T5: Map exceptions to HTTP responses

**What**: Extend the existing `GlobalExceptionHandler` (shared, in `com.moneytrail.api.error`)
with two more `@ExceptionHandler` methods: `ExpenseTypeNotFoundException` → 404,
`DuplicateExpenseTypeTitleException` → 409, each returning the existing `ApiError` body. No new
error-shape type is introduced.
**Where**: `src/main/java/com/moneytrail/api/error/GlobalExceptionHandler.java` (modify)
**Depends on**: T4
**Reuses**: `ApiError` record and `GlobalExceptionHandler` class already extended for
`revenue-type`
**Requirement**: EXT-01 (AC 6), EXT-03 (AC 9), EXT-04 (AC 11, AC 12), EXT-05 (AC 14)

**Done when**:

- [x] `GlobalExceptionHandler` has one `@ExceptionHandler` per exception from T4, returning the
      correct status and an `ApiError` body
- [x] The existing `distribution-method`/`revenue-type` exception handlers are untouched
- [x] `./mvnw -B verify` passes

**Tests**: none (exercised by T8's controller tests and T9's acceptance suite, which trigger each
exception and assert the resulting status + body)
**Gate**: build

**Commit**: `feat(expense-type): map domain exceptions to HTTP responses`

---

### T6: Create the request/response DTOs

**What**: `ExpenseTypeRequest` record with `title` (`@NotBlank @Size(max = 100)`), `description`
(`@Size(max = 500)`, nullable), `color` (`@NotBlank @Pattern(regexp = "^#[0-9A-Fa-f]{6}$")`). The
compact constructor trims `title` and `color`, and normalizes `description` by trimming it and
converting an empty-after-trim result to `null`, **before** the `@NotBlank`/`@Size`/`@Pattern`
constraints run (the trim-before-validate lesson from `revenue-type`). `ExpenseTypeResponse`
record exposes `id`, `title`, `description`, `color`, `createdAt`, `updatedAt`. Neither record has
an `id` field on the request side, so a client-supplied id has nothing to bind to (satisfies
AC 15 structurally).
**Where**: `src/main/java/com/moneytrail/api/expensetype/dto/ExpenseTypeRequest.java`,
`src/main/java/com/moneytrail/api/expensetype/dto/ExpenseTypeResponse.java`
**Depends on**: T2
**Reuses**: `ExpenseType` field names/types from T2 for the response mapping;
`RevenueTypeRequest`/`Response` as a style template
**Requirement**: EXT-01 (AC 2, 3, 4, 5, 16), EXT-02, EXT-03, EXT-04 (AC 2, 3, 4, 5, 16)

**Done when**:

- [x] `ExpenseTypeRequest` carries the bean-validation annotations and trims/normalizes as
      described above, in that order (normalize, then validate)
- [x] `ExpenseTypeResponse` exposes every field a client needs to display the type
- [x] `./mvnw -B verify` passes

**Tests**: none (the bean-validation annotations and normalization are exercised by T8's
controller tests and T9's acceptance suite, which assert the resulting 400s and the persisted
`null`/trimmed values)
**Gate**: build

**Commit**: `feat(expense-type): add request and response DTOs`

---

### T7: Create `ExpenseTypeService`

**What**: `ExpenseTypeService` interface + `ExpenseTypeServiceImpl` with `create(String title,
String description, String color)`, `findAll()`, `findById(UUID id)`, `update(UUID id, String
title, String description, String color)`, `delete(UUID id)`. Business rules: title must be unique
case-insensitively (trimmed), excluding the record's own current title on update (else
`DuplicateExpenseTypeTitleException`); id must exist for `findById`/`update`/`delete` (else
`ExpenseTypeNotFoundException`). `description` and `color` are persisted as received (already
normalized/validated by the DTO layer) with no further service-level transformation.
**Where**: `src/main/java/com/moneytrail/api/expensetype/ExpenseTypeService.java`,
`src/main/java/com/moneytrail/api/expensetype/ExpenseTypeServiceImpl.java`
**Depends on**: T3, T4
**Reuses**: `ExpenseTypeRepository` from T3, exception types from T4,
`RevenueTypeServiceImpl` as a style template
**Requirement**: EXT-01, EXT-02, EXT-03, EXT-04, EXT-05

**Done when**:

- [x] Every branch in **What** has a passing unit test in `ExpenseTypeServiceTest`, with the
      repository mocked via Mockito and every `verify(...)` call using an explicit argument or an
      `ArgumentCaptor` - never `any()`
- [x] Test count: 14 tests pass (C1-C14 below; no silent deletions)
- [x] `./mvnw -q test -Dtest=ExpenseTypeServiceTest` passes

**Tests**: unit
**Gate**: quick

**Commit**: `feat(expense-type): add ExpenseTypeService`

---

### T8: Create `ExpenseTypeController`

**What**: `@RestController` at `/api/expense-types` with `POST` (create, 201 + `Location`), `GET`
(list, 200), `GET /{id}` (200/404), `PUT /{id}` (200/404/409), `DELETE /{id}` (204/404),
delegating to `ExpenseTypeService` and mapping `ExpenseTypeRequest` / `ExpenseTypeResponse`.
**Where**: `src/main/java/com/moneytrail/api/expensetype/ExpenseTypeController.java`
**Depends on**: T5, T6, T7
**Reuses**: `ExpenseTypeService` from T7, DTOs from T6, `GlobalExceptionHandler` from T5,
`RevenueTypeController` as a style template
**Requirement**: EXT-01, EXT-02, EXT-03, EXT-04, EXT-05

**Done when**:

- [x] All 5 endpoints exist with the exact status codes from the spec's AC 1-14
- [x] Every endpoint has a passing unit test in `ExpenseTypeControllerTest` (standalone MockMvc +
      Mockito-mocked service, no Spring context - same style as `RevenueTypeControllerTest`),
      with every `verify(...)` call using an explicit argument or an `ArgumentCaptor` - never
      `any()`
- [x] Test count: 22 tests pass (C15-C36 below; no silent deletions)
- [x] `./mvnw -q test -Dtest=ExpenseTypeControllerTest` passes
- [x] `./mvnw -B verify` passes (full build gate, end of Phase 2)

**Tests**: unit
**Gate**: quick, then build (phase completion)

**Commit**: `feat(expense-type): add ExpenseTypeController`

---

### T9: Create the `ExpenseTypeAcceptanceTest` suite

**What**: An acceptance-test class using `@SpringBootTest(webEnvironment =
SpringBootTest.WebEnvironment.MOCK)` + `@AutoConfigureMockMvc` + `@Transactional` (so each test
runs in the real Spring context against the real Postgres instance, through the full
controller→service→repository→DB stack, and rolls back after each test). Exercises every AC
end-to-end at least once: the full create/list/get/update/delete lifecycle, every 400/404/409
branch (including the color-format variants: missing `#`, 3-digit shorthand, non-hex character),
null-description persistence, and the duplicate-title/keep-own-title edge cases.
**Where**: `src/test/java/com/moneytrail/api/expensetype/ExpenseTypeAcceptanceTest.java`
**Depends on**: T8
**Reuses**: the full stack built in T1-T8; no mocks - this is the one test class in the feature
that talks to a real database; `RevenueTypeAcceptanceTest` as a style template
**Requirement**: EXT-01, EXT-02, EXT-03, EXT-04, EXT-05

**Done when**:

- [x] Postgres is reachable (`docker-compose up -d` locally; already provided as a CI service) and
      `./mvnw -q test -Dtest=ExpenseTypeAcceptanceTest` passes against it
- [x] Every scenario in **What** has a passing test, named in C37-C58 below (C57-C58 added in the
      verification round; no silent deletions): Test count: 22 tests pass
- [x] `./mvnw -B verify` passes (full build gate, end of Phase 3 - feature complete)

**Tests**: acceptance (e2e)
**Gate**: acceptance, then build (phase completion)

**Commit**: `test(expense-type): add end-to-end acceptance suite`

---

## Checks

**Build**: `./mvnw -B verify`

**Note on proofs:** same as `revenue-type`/`distribution-method` - Maven Surefire prints no
per-test console line on a pass, so each check below is a lone proof targeting exactly one test
method with `-Dtest=Class#method -DfailIfNoTests=true`, which makes Maven fail (non-zero exit)
when the filter matches no test, so a renamed or typo'd method name is caught.

### Service layer (`ExpenseTypeServiceTest`)

**C1** - Creating a type with a unique title is saved with a server-generated id and all fields
(EXT-01, AC 1, AC 15)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_savesAndReturnsType_whenValidAndTitleUnique`

**C2** - A title matching an existing one case-insensitively is rejected on create (EXT-01, AC 6)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_throwsDuplicate_whenTitleExistsCaseInsensitive`

**C3** - A title differing only by whitespace is treated as duplicate on create (EXT-01, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_throwsDuplicate_whenTitleDiffersOnlyByWhitespace`

**C4** - Creating with a `null` description is saved without error (EXT-01, AC 16)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_savesWithNullDescription_whenDescriptionNull`

**C5** - Listing returns every type ordered by `createdAt` ascending (EXT-02, AC 7)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#findAll_returnsAllOrderedByCreatedAtAscending`

**C6** - Fetching an existing id returns that type (EXT-03, AC 8)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#findById_returnsType_whenExists`

**C7** - Fetching a missing id raises not-found (EXT-03, AC 9)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#findById_throwsNotFound_whenIdMissing`

**C8** - Updating an existing type with a valid body saves the new title/description/color
(EXT-04, AC 10)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_savesChangesAndReturnsType_whenExistsAndValid`

**C9** - Updating a missing id raises not-found, nothing is saved (EXT-04, AC 11)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_throwsNotFound_whenIdMissing`

**C10** - Updating to a title used by a *different* type raises duplicate (EXT-04, AC 12)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_throwsDuplicate_whenTitleUsedByDifferentType`

**C11** - Updating a type while keeping its own current title is accepted (EXT-04, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_allowsSameTypeKeepingItsOwnTitle`

**C12** - Updating to clear the description to `null` is saved (EXT-04, AC 16)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_savesNullDescription_whenDescriptionClearedToNull`

**C13** - Deleting an existing type removes it (EXT-05, AC 13)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#delete_removesType_whenExists`

**C14** - Deleting a missing id raises not-found (EXT-05, AC 14)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#delete_throwsNotFound_whenIdMissing`

### Controller layer (`ExpenseTypeControllerTest`)

**C15** - `POST` with a valid body responds 201 with a `Location` header pointing at the created
resource (EXT-01, AC 1)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithLocationHeader_whenServiceSucceeds`

**C16** - `POST`/`PUT` with a blank title responds 400 (EXT-01/04, AC 2)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleBlank`

**C17** - `POST`/`PUT` with a title over 100 characters responds 400 (EXT-01/04, AC 3)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleTooLong`

**C18** - A title that is exactly 100 characters after trim is accepted (EXT-01, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201_whenTitleIsExactly100CharsAfterTrim`

**C19** - A title that is 101 characters after trim is rejected (EXT-01, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleIs101CharsAfterTrim`

**C20** - `POST`/`PUT` with a description over 500 characters responds 400 (EXT-01/04, AC 4)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenDescriptionTooLong`

**C21** - A description that is exactly 500 characters after trim is accepted (EXT-01, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201_whenDescriptionIsExactly500CharsAfterTrim`

**C22** - A description that is 501 characters after trim is rejected (EXT-01, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenDescriptionIs501CharsAfterTrim`

**C23** - Creating with no `description` field returns 201 with `description: null` (EXT-01,
AC 16)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithNullDescription_whenDescriptionAbsent`

**C24** - Creating with a blank/whitespace-only `description` returns 201 with `description: null`
(EXT-01, AC 16, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithNullDescription_whenDescriptionBlank`

**C25** - `POST`/`PUT` with a missing `color` responds 400 (EXT-01/04, AC 5)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenColorMissing`

**C26** - `POST`/`PUT` with a malformed `color` responds 400 (EXT-01/04, AC 5)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenColorMalformed`

**C27** - `POST` responds 409 when the service rejects a duplicate title (EXT-01, AC 6)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns409_whenServiceThrowsDuplicate`

**C28** - `GET` (list) responds 200 with every type (EXT-02, AC 7)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#listTypes_returns200WithAllTypes_whenServiceReturnsThem`

**C29** - `GET` (list) responds 200 with an empty array when none exist (EXT-02, AC 7)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#listTypes_returns200WithEmptyArray_whenNoneExist`

**C30** - `GET /{id}` responds 200 with the type when it exists (EXT-03, AC 8)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#getType_returns200WithBody_whenExists`

**C31** - `GET /{id}` responds 404 when the id doesn't exist (EXT-03, AC 9)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#getType_returns404_whenServiceThrowsNotFound`

**C32** - `PUT /{id}` responds 200 with the updated type when it succeeds (EXT-04, AC 10)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns200WithUpdatedBody_whenServiceSucceeds`

**C33** - `PUT /{id}` responds 404 when the id doesn't exist (EXT-04, AC 11)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns404_whenServiceThrowsNotFound`

**C34** - `PUT /{id}` responds 409 when the service rejects a duplicate title (EXT-04, AC 12)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns409_whenServiceThrowsDuplicate`

**C35** - `DELETE /{id}` responds 204 when the id exists (EXT-05, AC 13)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#deleteType_returns204_whenServiceSucceeds`

**C36** - `DELETE /{id}` responds 404 when the id doesn't exist (EXT-05, AC 14)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#deleteType_returns404_whenServiceThrowsNotFound`

### Acceptance layer (`ExpenseTypeAcceptanceTest`, real Postgres end-to-end)

**C37** - Creating an expense type end-to-end persists it and responds 201 with a `Location`
header (EXT-01, AC 1, AC 15)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_persistsAndReturns201WithLocation`

**C38** - Creating with a blank title responds 400 end-to-end, nothing persisted (EXT-01, AC 2)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleBlank`

**C39** - Creating with a title over 100 characters responds 400 end-to-end (EXT-01, AC 3)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleExceeds100Chars`

**C40** - Creating with a description over 500 characters responds 400 end-to-end (EXT-01, AC 4)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenDescriptionExceeds500Chars`

**C41** - Creating with a color missing its leading `#` responds 400 end-to-end (EXT-01, AC 5)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorMissingHash`

**C42** - Creating with a 3-digit shorthand color (e.g. `#ABC`) responds 400 end-to-end (EXT-01,
AC 5, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorIsShorthandThreeDigits`

**C43** - Creating with a color containing a non-hex character responds 400 end-to-end (EXT-01,
AC 5, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorHasNonHexCharacter`

**C44** - Creating with a lowercase color is accepted and persisted exactly as submitted (EXT-01,
Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns201_whenColorIsLowercaseAndStoredAsSubmitted`

**C45** - Creating with no `description` field persists `description` as `null` (EXT-01, AC 16)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_storesNullDescription_whenDescriptionAbsent`

**C46** - Creating with a blank/whitespace-only `description` persists it as `null` (EXT-01,
AC 16, Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_storesNullDescription_whenDescriptionBlank`

**C47** - Creating with a title duplicating an existing one (case-insensitive) responds 409
end-to-end against the real unique index, nothing new persisted (EXT-01, AC 6)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns409_whenTitleDuplicatesExistingCaseInsensitive`

**C48** - Listing end-to-end returns every persisted type (EXT-02, AC 7)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#listExpenseTypes_returns200WithAllPersistedTypes`

**C49** - Fetching an existing id end-to-end responds 200 with that type (EXT-03, AC 8)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#getExpenseType_returns200_whenExists`

**C50** - Fetching a missing id end-to-end responds 404 (EXT-03, AC 9)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#getExpenseType_returns404_whenMissing`

**C51** - Updating end-to-end persists the new title/description/color and responds 200 (EXT-04,
AC 10)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns200AndPersistsChange_whenValid`

**C52** - Updating a missing id end-to-end responds 404, nothing created (EXT-04, AC 11)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns404_whenIdMissing`

**C53** - Updating to a title used by a different type end-to-end responds 409 (EXT-04, AC 12)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns409_whenTitleDuplicatesDifferentType`

**C54** - Updating a type while keeping its own current title end-to-end is accepted (EXT-04,
Edge Cases)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_isAccepted_whenKeepingOwnTitle`

**C55** - Deleting end-to-end removes the record and responds 204 (EXT-05, AC 13)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#deleteExpenseType_returns204AndRemovesRecord_whenExists`

**C56** - Deleting a missing id end-to-end responds 404 (EXT-05, AC 14)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#deleteExpenseType_returns404_whenIdMissing`

### Verification-round additions (Verifier finding 1 and 2, round 1)

**C57** - A client-supplied `id` in the request body is ignored; the server generates its own id
end-to-end (EXT-01, AC 15)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_ignoresClientSuppliedId_andGeneratesServerSideId`

**C58** - The real database unique index on `lower(title)` rejects a duplicate title even when the
service-layer pre-check is bypassed (EXT-01, AC 6 - DB constraint, not just the application check)
Proof: `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#expenseTypesTable_rejectsDuplicateTitleAtDatabaseLevel_whenUniqueIndexViolated`

---

## Handoff

The feature's live state, written as it happens - a compaction gives no warning.

**Settled mid-build:** Postgres was not running locally when `validate_tasks.py --execute` first
ran (`localhost:5432 refused`) - started it via `docker-compose up -d` before the gate was
re-run and passed green.
**Dispatched:** Batch worker 1 (T1-T8, Phase 1+2) at HEAD 4aaad4d - **returned**: all 8 tasks
done, commits b07ff09/c17a0a3/92f1a9b/aa22276/b88f4fa/7d2ad00/a672ec0/0aca181, 108 tests passing,
`./mvnw -B verify` green. One judgment call (not a deviation from task text): `title` is trimmed
again defensively in `ExpenseTypeServiceImpl` (mirroring `RevenueTypeServiceImpl`), needed so
`service.create(...)` called directly (bypassing the DTO) still treats a whitespace-only-differing
title as a duplicate (C3). Batch worker 2 (T9, Phase 3) at HEAD 0aca181 - dispatched,
**returned**: T9 done, 20/20 tests pass (C37-C56), `./mvnw -B verify` green (128 tests total
across the repo). `check_proofs.py expense-type` at HEAD 09d8132: 57 pass, 0 fail, tree clean.
Verifier at HEAD 09d8132 (no capture cited anywhere in this feature, so no screens sub-agent) -
**returned**: verdict FAIL, 2 findings (see verification.md), fixed in one pass in commit
85ddbbb: (1) AC 15 ("client-supplied id ignored") had no test that ever sent an `id` field -
added C57. (2) C47/the Test Coverage Matrix claimed the real DB unique index was exercised, but
the service's own duplicate check always intercepted first - added C58, which calls
`repository.saveAndFlush(...)` directly to bypass the service and confirm the real constraint.
`check_proofs.py expense-type` re-run at HEAD 85ddbbb: 59 pass, 0 fail, tree clean.
`validate_verification.py expense-type`: 0 errors. Two lessons recorded (L-006, L-007, both
`weak_test`, both `candidate`).
**Walked:** none (REST API only, no screens)

---

## Phase Execution Map

```
Phase 1 → Phase 2 → Phase 3

Phase 1:  T1 ------→ T2 ------→ T3
Phase 2:  T4 ------→ T5
          T2 ------→ T6
          T3 ------→ T7
          T4 ------→ T7
          T5 ------→ T8
          T6 ------→ T8
          T7 ------→ T8
Phase 3:  T8 ------→ T9
```

Execution is strictly sequential. 9 tasks total: just over the ~8-task single-batch threshold, so
the sub-agent offer is presented before Execute begins (batch split at the Phase 2/Phase 3
boundary: Phase 1 + Phase 2 = 8 tasks, Phase 3 = 1 task) - the user may decline and run it inline.
