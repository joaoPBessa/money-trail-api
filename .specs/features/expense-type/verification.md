# Expense Type verification

**Verdict**: PASS (round 1 was FAIL with 2 findings; both fixed in commit 85ddbbb - see Findings)
**Proofs**: `proofs.md` at 09d8132 (round 1: 57 pass, 0 fail, tree clean; HEAD 28d5b90 differed
only by docs bookkeeping in `.specs/`, no production or test code changed - confirmed via
`git diff 09d8132 28d5b90 --stat`); re-run after the fix at HEAD 85ddbbb (round 2) adds C57-C58
**Verifier**: independent sub-agent (author != verifier)

## Checks

| Check | Test | Holds |
| --- | --- | --- |
| C1 | `ExpenseTypeServiceTest#create_savesAndReturnsType_whenValidAndTitleUnique` | yes |
| C2 | `ExpenseTypeServiceTest#create_throwsDuplicate_whenTitleExistsCaseInsensitive` | yes |
| C3 | `ExpenseTypeServiceTest#create_throwsDuplicate_whenTitleDiffersOnlyByWhitespace` | yes |
| C4 | `ExpenseTypeServiceTest#create_savesWithNullDescription_whenDescriptionNull` | yes |
| C5 | `ExpenseTypeServiceTest#findAll_returnsAllOrderedByCreatedAtAscending` | yes |
| C6 | `ExpenseTypeServiceTest#findById_returnsType_whenExists` | yes |
| C7 | `ExpenseTypeServiceTest#findById_throwsNotFound_whenIdMissing` | yes |
| C8 | `ExpenseTypeServiceTest#update_savesChangesAndReturnsType_whenExistsAndValid` | yes |
| C9 | `ExpenseTypeServiceTest#update_throwsNotFound_whenIdMissing` | yes |
| C10 | `ExpenseTypeServiceTest#update_throwsDuplicate_whenTitleUsedByDifferentType` | yes |
| C11 | `ExpenseTypeServiceTest#update_allowsSameTypeKeepingItsOwnTitle` | yes |
| C12 | `ExpenseTypeServiceTest#update_savesNullDescription_whenDescriptionClearedToNull` | yes |
| C13 | `ExpenseTypeServiceTest#delete_removesType_whenExists` | yes |
| C14 | `ExpenseTypeServiceTest#delete_throwsNotFound_whenIdMissing` | yes |
| C15 | `ExpenseTypeControllerTest#createType_returns201WithLocationHeader_whenServiceSucceeds` | yes |
| C16 | `ExpenseTypeControllerTest#createType_returns400_whenTitleBlank` | yes |
| C17 | `ExpenseTypeControllerTest#createType_returns400_whenTitleTooLong` | yes |
| C18 | `ExpenseTypeControllerTest#createType_returns201_whenTitleIsExactly100CharsAfterTrim` | yes |
| C19 | `ExpenseTypeControllerTest#createType_returns400_whenTitleIs101CharsAfterTrim` | yes |
| C20 | `ExpenseTypeControllerTest#createType_returns400_whenDescriptionTooLong` | yes |
| C21 | `ExpenseTypeControllerTest#createType_returns201_whenDescriptionIsExactly500CharsAfterTrim` | yes |
| C22 | `ExpenseTypeControllerTest#createType_returns400_whenDescriptionIs501CharsAfterTrim` | yes |
| C23 | `ExpenseTypeControllerTest#createType_returns201WithNullDescription_whenDescriptionAbsent` | yes |
| C24 | `ExpenseTypeControllerTest#createType_returns201WithNullDescription_whenDescriptionBlank` | yes |
| C25 | `ExpenseTypeControllerTest#createType_returns400_whenColorMissing` | yes |
| C26 | `ExpenseTypeControllerTest#createType_returns400_whenColorMalformed` | yes |
| C27 | `ExpenseTypeControllerTest#createType_returns409_whenServiceThrowsDuplicate` | yes |
| C28 | `ExpenseTypeControllerTest#listTypes_returns200WithAllTypes_whenServiceReturnsThem` | yes |
| C29 | `ExpenseTypeControllerTest#listTypes_returns200WithEmptyArray_whenNoneExist` | yes |
| C30 | `ExpenseTypeControllerTest#getType_returns200WithBody_whenExists` | yes |
| C31 | `ExpenseTypeControllerTest#getType_returns404_whenServiceThrowsNotFound` | yes |
| C32 | `ExpenseTypeControllerTest#updateType_returns200WithUpdatedBody_whenServiceSucceeds` | yes |
| C33 | `ExpenseTypeControllerTest#updateType_returns404_whenServiceThrowsNotFound` | yes |
| C34 | `ExpenseTypeControllerTest#updateType_returns409_whenServiceThrowsDuplicate` | yes |
| C35 | `ExpenseTypeControllerTest#deleteType_returns204_whenServiceSucceeds` | yes |
| C36 | `ExpenseTypeControllerTest#deleteType_returns404_whenServiceThrowsNotFound` | yes |
| C37 | `ExpenseTypeAcceptanceTest#createExpenseType_persistsAndReturns201WithLocation` | yes |
| C38 | `ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleBlank` | yes |
| C39 | `ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleExceeds100Chars` | yes |
| C40 | `ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenDescriptionExceeds500Chars` | yes |
| C41 | `ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorMissingHash` | yes |
| C42 | `ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorIsShorthandThreeDigits` | yes |
| C43 | `ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorHasNonHexCharacter` | yes |
| C44 | `ExpenseTypeAcceptanceTest#createExpenseType_returns201_whenColorIsLowercaseAndStoredAsSubmitted` | yes |
| C45 | `ExpenseTypeAcceptanceTest#createExpenseType_storesNullDescription_whenDescriptionAbsent` | yes |
| C46 | `ExpenseTypeAcceptanceTest#createExpenseType_storesNullDescription_whenDescriptionBlank` | yes |
| C47 | `ExpenseTypeAcceptanceTest#createExpenseType_returns409_whenTitleDuplicatesExistingCaseInsensitive` | yes (see Findings - the "real unique index" part of its claim is not actually exercised) |
| C48 | `ExpenseTypeAcceptanceTest#listExpenseTypes_returns200WithAllPersistedTypes` | yes |
| C49 | `ExpenseTypeAcceptanceTest#getExpenseType_returns200_whenExists` | yes |
| C50 | `ExpenseTypeAcceptanceTest#getExpenseType_returns404_whenMissing` | yes |
| C51 | `ExpenseTypeAcceptanceTest#updateExpenseType_returns200AndPersistsChange_whenValid` | yes |
| C52 | `ExpenseTypeAcceptanceTest#updateExpenseType_returns404_whenIdMissing` | yes |
| C53 | `ExpenseTypeAcceptanceTest#updateExpenseType_returns409_whenTitleDuplicatesDifferentType` | yes |
| C54 | `ExpenseTypeAcceptanceTest#updateExpenseType_isAccepted_whenKeepingOwnTitle` | yes |
| C55 | `ExpenseTypeAcceptanceTest#deleteExpenseType_returns204AndRemovesRecord_whenExists` | yes |
| C56 | `ExpenseTypeAcceptanceTest#deleteExpenseType_returns404_whenIdMissing` | yes |
| C57 | `ExpenseTypeAcceptanceTest#createExpenseType_ignoresClientSuppliedId_andGeneratesServerSideId` | yes |
| C58 | `ExpenseTypeAcceptanceTest#expenseTypesTable_rejectsDuplicateTitleAtDatabaseLevel_whenUniqueIndexViolated` | yes |

**Trim-before-validate (bug-class replay check):** `ExpenseTypeRequest`'s compact constructor
(`src/main/java/com/moneytrail/api/expensetype/dto/ExpenseTypeRequest.java:12-21`) trims
`title`/`color` and normalizes `description` (trim, then empty-after-trim -> `null`) before the
record's fields are read by `@NotBlank`/`@Size`/`@Pattern`, since Jackson deserialization invokes
this constructor before Bean Validation runs on the constructed instance. C18/C19 (title,
102/103 raw chars trimming to exactly 100/101) and C21/C22 (description, 502/503 raw chars
trimming to exactly 500/501) send raw strings whose *un-trimmed* length would get the wrong
verdict if validation ran before the trim, and assert against the *trimmed* value in the response
body - these would fail under the `revenue-type`-style regression. Confirmed not reintroduced.

**Color regex (`^#[0-9A-Fa-f]{6}$`):** verified against the production regex directly - rejects
missing `#` (C25/C41), 3-digit shorthand (C42), non-hex characters (C26/C43); case-insensitive on
input and stored exactly as submitted, never normalized (C44, and every other test using
`#FF5733`/`#000000` verbatim end to end). `ExpenseTypeRequest` only ever calls `color.trim()` -
no case folding, no internal-whitespace stripping.

**Title uniqueness (case-insensitive, trim-insensitive, excludes own title on update):** C2/C3
(create), C10/C11 (update) at the service layer with explicit Mockito arguments/`ArgumentCaptor`
(no `any()`), and C47/C53/C54 at the acceptance layer against the real repository/DB.

**Description null-normalization (absent/`null`/`""`/whitespace-only -> persisted `null`):**
exercised at the DTO/controller layer (C23/C24, asserting the response body, not just status) and
again at the acceptance layer (C45/C46, asserting the row persisted in the real DB, not just the
response). Service-layer C4/C12 confirm `null` flows through unchanged once already normalized.

## Own examples (not in any check, run as throwaway tests at HEAD, not committed)

1. **Title 100 raw characters, fewer after trim** - `" " + "a".repeat(99)` (100 raw chars, 99
   after trim) constructed via `ExpenseTypeRequest` and validated with `jakarta.validation`
   directly: zero constraint violations, as expected (trim happens first, 99 <= 100). Confirms the
   trim-before-validate ordering doesn't accidentally reject a short-after-trim value either.
2. **7-raw-character color with internal whitespace** - `" #1A2 B3 "` (9 raw chars, trims via
   `.trim()` to `"#1A2 B3"`, 7 chars with an internal space) constructed the same way: one
   `ConstraintViolation` on `color`, as expected - `.trim()` only strips leading/trailing
   whitespace, so an internal space is never silently absorbed into a false-valid 6-digit hex
   string.

Both ran green; neither surfaced a finding.

## Findings

| Finding | Evidence | Fix | Closed |
| --- | --- | --- | --- |
| AC 15's substantive claim - "a client-supplied `id` in the request body SHALL be ignored" - has no test anywhere in C1-C56, even though C1 and C37 cite AC 15 as covered. Both only prove a server-generated id exists when the request omits `id`; neither ever sends an `id` field. Behavior is currently correct (confirmed via a throwaway `MockMvc` probe posting a body with an extra `"id"` field: `201 Created`, field silently dropped, not a `400` from unknown-property rejection) but is unprotected by any regression test. | `ExpenseTypeServiceTest#create_savesAndReturnsType_whenValidAndTitleUnique` and `ExpenseTypeAcceptanceTest#createExpenseType_persistsAndReturns201WithLocation` never include an `id` field in their request bodies; no other check does either. | Add one controller or acceptance test that `POST`s a body containing a client-supplied `id` and asserts `201` with a server-generated id in the response/`Location` (not the submitted one). | commit 85ddbbb, added C57 (`ExpenseTypeAcceptanceTest#createExpenseType_ignoresClientSuppliedId_andGeneratesServerSideId`) |
| The Test Coverage Matrix's "Note on Repository/Entity scope" and C47's description both claim the acceptance suite exercises "the real unique index"/"the real constraint end-to-end." In practice `ExpenseTypeServiceImpl.create` (`existsByTitleIgnoreCase`) always intercepts a duplicate and throws before any insert reaches the DB, so the DB-level unique index on `lower(title)` is never actually hit by C47 or any other test. If `V4__create_expense_types_table.sql`'s `CREATE UNIQUE INDEX ux_expense_types_title` were deleted entirely, all 57 checks would still pass. | `ExpenseTypeServiceImpl.java:21-26` (service-layer check runs first); no test in `ExpenseTypeAcceptanceTest.java` or elsewhere calls `repository.save(...)` directly to force a path around the service check. | Either soften the Test Coverage Matrix/C47 wording to stop claiming DB-index coverage, or add a repository-level test that inserts two rows differing only by case directly through `ExpenseTypeRepository`/`EntityManager` and asserts the DB throws a constraint violation. | commit 85ddbbb, added C58 (`ExpenseTypeAcceptanceTest#expenseTypesTable_rejectsDuplicateTitleAtDatabaseLevel_whenUniqueIndexViolated`, uses `repository.saveAndFlush(...)` directly to bypass the service check and confirmed `DataIntegrityViolationException`/SQLState 23505 from the real unique index) |

Both findings are coverage/documentation-accuracy gaps, not functional defects - the two own
examples and the throwaway `id`-ignoring probe above confirm the actual runtime behavior is
correct in both cases.
