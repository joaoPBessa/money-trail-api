# expense-type proofs

**HEAD**: 85ddbbb
**Tree**: clean
**Shell**: C:/Program Files/Git\bin\bash.exe
**Result**: 59 pass, 0 fail

| Check | Proof | Result |
| --- | --- | --- |
| C1 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_savesAndReturnsType_whenValidAndTitle` | pass |
| C2 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_throwsDuplicate_whenTitleExistsCaseIn` | pass |
| C3 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_throwsDuplicate_whenTitleDiffersOnlyB` | pass |
| C4 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_savesWithNullDescription_whenDescript` | pass |
| C5 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#findAll_returnsAllOrderedByCreatedAtAscendin` | pass |
| C6 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#findById_returnsType_whenExists` | pass |
| C7 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#findById_throwsNotFound_whenIdMissing` | pass |
| C8 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_savesChangesAndReturnsType_whenExists` | pass |
| C9 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_throwsNotFound_whenIdMissing` | pass |
| C10 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_throwsDuplicate_whenTitleUsedByDiffer` | pass |
| C11 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_allowsSameTypeKeepingItsOwnTitle` | pass |
| C12 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_savesNullDescription_whenDescriptionC` | pass |
| C13 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#delete_removesType_whenExists` | pass |
| C14 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#delete_throwsNotFound_whenIdMissing` | pass |
| C15 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithLocationHeader_w` | pass |
| C16 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleBlank` | pass |
| C17 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleTooLong` | pass |
| C18 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201_whenTitleIsExactly1` | pass |
| C19 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleIs101Chars` | pass |
| C20 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenDescriptionTooL` | pass |
| C21 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201_whenDescriptionIsEx` | pass |
| C22 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenDescriptionIs50` | pass |
| C23 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithNullDescription_` | pass |
| C24 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithNullDescription_` | pass |
| C25 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenColorMissing` | pass |
| C26 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenColorMalformed` | pass |
| C27 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns409_whenServiceThrowsDu` | pass |
| C28 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#listTypes_returns200WithAllTypes_whenServ` | pass |
| C29 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#listTypes_returns200WithEmptyArray_whenNo` | pass |
| C30 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#getType_returns200WithBody_whenExists` | pass |
| C31 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#getType_returns404_whenServiceThrowsNotFo` | pass |
| C32 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns200WithUpdatedBody_when` | pass |
| C33 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns404_whenServiceThrowsNo` | pass |
| C34 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns409_whenServiceThrowsDu` | pass |
| C35 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#deleteType_returns204_whenServiceSucceeds` | pass |
| C36 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#deleteType_returns404_whenServiceThrowsNo` | pass |
| C37 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_persistsAndReturns201Wi` | pass |
| C38 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleBla` | pass |
| C39 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleExc` | pass |
| C40 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenDescript` | pass |
| C41 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorMis` | pass |
| C42 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorIsS` | pass |
| C43 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorHas` | pass |
| C44 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns201_whenColorIsL` | pass |
| C45 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_storesNullDescription_w` | pass |
| C46 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_storesNullDescription_w` | pass |
| C47 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns409_whenTitleDup` | pass |
| C48 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#listExpenseTypes_returns200WithAllPersist` | pass |
| C49 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#getExpenseType_returns200_whenExists` | pass |
| C50 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#getExpenseType_returns404_whenMissing` | pass |
| C51 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns200AndPersistsCh` | pass |
| C52 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns404_whenIdMissin` | pass |
| C53 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns409_whenTitleDup` | pass |
| C54 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_isAccepted_whenKeepingO` | pass |
| C55 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#deleteExpenseType_returns204AndRemovesRec` | pass |
| C56 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#deleteExpenseType_returns404_whenIdMissin` | pass |
| C57 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_ignoresClientSuppliedId` | pass |
| C58 | `./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#expenseTypesTable_rejectsDuplicateTitleAt` | pass |
| Build | `./mvnw -B verify` | pass |

## Output

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_savesAndReturnsType_whenValidAndTitle` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_throwsDuplicate_whenTitleExistsCaseIn` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_throwsDuplicate_whenTitleDiffersOnlyB` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#create_savesWithNullDescription_whenDescript` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#findAll_returnsAllOrderedByCreatedAtAscendin` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#findById_returnsType_whenExists` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#findById_throwsNotFound_whenIdMissing` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_savesChangesAndReturnsType_whenExists` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_throwsNotFound_whenIdMissing` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_throwsDuplicate_whenTitleUsedByDiffer` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_allowsSameTypeKeepingItsOwnTitle` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#update_savesNullDescription_whenDescriptionC` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#delete_removesType_whenExists` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#delete_throwsNotFound_whenIdMissing` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithLocationHeader_w` - exit 0

```
18:31:45.906 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:31:46.192 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:31:46.194 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:31:46.198 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleBlank` - exit 0

```
18:31:55.829 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:31:56.197 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:31:56.199 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:31:56.203 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:31:56.564 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value []; codes [NotBlank.expenseTypeRequest.title,NotBlank.title,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title]]; default message [must not be blank]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleTooLong` - exit 0

```
18:32:06.196 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:32:06.488 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:32:06.490 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:32:06.493 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:32:06.763 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value [aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa]; codes [Size.expenseTypeRequest.title,Size.title,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title],100,0]; default message [size must be between 0 and 100]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201_whenTitleIsExactly1` - exit 0

```
18:32:19.167 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:32:19.461 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:32:19.463 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:32:19.467 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleIs101Chars` - exit 0

```
18:32:31.742 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:32:32.041 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:32:32.043 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:32:32.046 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:32:32.284 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value [aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa]; codes [Size.expenseTypeRequest.title,Size.title,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title],100,0]; default message [size must be between 0 and 100]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenDescriptionTooL` - exit 0

```
18:32:46.524 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:32:46.814 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:32:46.816 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:32:46.820 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:32:47.059 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'description': rejected value [ddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd]; codes [Size.expenseTypeRequest.description,Size.description,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.description,description]; arguments []; default message [description],500,0]; default message [size must be between 0 and 500]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201_whenDescriptionIsEx` - exit 0

```
18:32:59.955 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:33:00.229 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:33:00.230 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:33:00.233 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenDescriptionIs50` - exit 0

```
18:33:13.000 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:33:13.297 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:33:13.299 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:33:13.303 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:33:13.558 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'description': rejected value [ddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd]; codes [Size.expenseTypeRequest.description,Size.description,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.description,description]; arguments []; default message [description],500,0]; default message [size must be between 0 and 500]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithNullDescription_` - exit 0

```
18:33:24.048 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:33:24.311 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:33:24.313 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:33:24.316 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithNullDescription_` - exit 0

```
18:33:44.557 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:33:44.817 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:33:44.819 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:33:44.822 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenColorMissing` - exit 0

```
18:33:53.966 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:33:54.258 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:33:54.260 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:33:54.264 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:33:54.481 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [null]; codes [NotBlank.expenseTypeRequest.color,NotBlank.color,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color]]; default message [must not be blank]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenColorMalformed` - exit 0

```
18:34:04.494 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:34:04.779 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:34:04.780 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:34:04.784 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:34:05.001 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [FF5733]; codes [Pattern.expenseTypeRequest.color,Pattern.color,Pattern.java.lang.String,Pattern]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color],[Ljakarta.validation.constraints.Pattern$Flag;@65859b44,^#[0-9A-Fa-f]{6}$]; default message [must match "^#[0-9A-Fa-f]{6}$"]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns409_whenServiceThrowsDu` - exit 0

```
18:34:14.476 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:34:14.740 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:34:14.742 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:34:14.745 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#listTypes_returns200WithAllTypes_whenServ` - exit 0

```
18:34:24.458 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:34:24.721 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:34:24.723 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:34:24.726 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#listTypes_returns200WithEmptyArray_whenNo` - exit 0

```
18:34:34.603 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:34:34.868 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:34:34.869 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:34:34.872 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 1 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#getType_returns200WithBody_whenExists` - exit 0

```
18:34:44.047 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:34:44.319 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:34:44.320 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:34:44.324 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#getType_returns404_whenServiceThrowsNotFo` - exit 0

```
18:34:53.878 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:34:54.158 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:34:54.160 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:34:54.164 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 3 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns200WithUpdatedBody_when` - exit 0

```
18:35:07.099 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:35:07.391 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:35:07.393 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:35:07.396 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 3 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns404_whenServiceThrowsNo` - exit 0

```
18:35:24.504 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:35:24.769 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:35:24.771 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:35:24.775 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns409_whenServiceThrowsDu` - exit 0

```
18:35:34.554 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:35:34.816 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:35:34.818 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:35:34.821 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#deleteType_returns204_whenServiceSucceeds` - exit 0

```
18:35:44.743 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:35:45.013 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:35:45.015 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:35:45.020 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#deleteType_returns404_whenServiceThrowsNo` - exit 0

```
18:35:54.618 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:35:54.901 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:35:54.903 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:35:54.906 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 1 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_persistsAndReturns201Wi` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:36:15.713-03:00  INFO 13876 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:36:15.807-03:00  INFO 13876 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:36:15.886-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:36:16.689-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:36:16.690-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:36:16.697-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:36:16.704-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:36:16.760-03:00  INFO 13876 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.664 seconds (process running for 5.827)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleBla` - exit 0

```
2026-11-30T18:36:33.322-03:00  INFO 14788 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:36:33.452-03:00  INFO 14788 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:36:33.522-03:00  INFO 14788 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:36:34.348-03:00  INFO 14788 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:36:34.349-03:00  INFO 14788 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:36:34.357-03:00  INFO 14788 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:36:34.365-03:00  INFO 14788 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 16 ms
2026-11-30T18:36:34.418-03:00  INFO 14788 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.238 seconds (process running for 5.39)
2026-11-30T18:36:35.133-03:00  WARN 14788 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value []; codes [NotBlank.expenseTypeRequest.title,NotBlank.title,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title]]; default message [must not be blank]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleExc` - exit 0

```
2026-11-30T18:36:47.359-03:00  INFO 10324 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:36:47.468-03:00  INFO 10324 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:36:47.530-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:36:48.327-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:36:48.328-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:36:48.337-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:36:48.345-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 16 ms
2026-11-30T18:36:48.397-03:00  INFO 10324 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.126 seconds (process running for 5.279)
2026-11-30T18:36:49.082-03:00  WARN 10324 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value [aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa]; codes [Size.expenseTypeRequest.title,Size.title,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title],100,0]; default message [size must be between 0 and 100]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenDescript` - exit 0

```
2026-11-30T18:37:01.095-03:00  INFO 22196 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:37:01.242-03:00  INFO 22196 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:37:01.323-03:00  INFO 22196 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:37:02.029-03:00  INFO 22196 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:37:02.030-03:00  INFO 22196 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:37:02.036-03:00  INFO 22196 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:37:02.045-03:00  INFO 22196 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:37:02.101-03:00  INFO 22196 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.16 seconds (process running for 5.227)
2026-11-30T18:37:02.743-03:00  WARN 22196 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'description': rejected value [aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa]; codes [Size.expenseTypeRequest.description,Size.description,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.description,description]; arguments []; default message [description],500,0]; default message [size must be between 0 and 500]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorMis` - exit 0

```
2026-11-30T18:37:27.714-03:00  INFO 9756 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:37:27.762-03:00  INFO 9756 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:37:27.829-03:00  INFO 9756 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:37:28.637-03:00  INFO 9756 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:37:28.638-03:00  INFO 9756 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:37:28.646-03:00  INFO 9756 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:37:28.655-03:00  INFO 9756 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 17 ms
2026-11-30T18:37:28.718-03:00  INFO 9756 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.381 seconds (process running for 5.602)
2026-11-30T18:37:29.355-03:00  WARN 9756 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [FF5733]; codes [Pattern.expenseTypeRequest.color,Pattern.color,Pattern.java.lang.String,Pattern]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color],[Ljakarta.validation.constraints.Pattern$Flag;@59631e2a,^#[0-9A-Fa-f]{6}$]; default message [must match "^#[0-9A-Fa-f]{6}$"]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorIsS` - exit 0

```
2026-11-30T18:37:49.794-03:00  INFO 24420 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:37:49.865-03:00  INFO 24420 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:37:49.970-03:00  INFO 24420 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:37:50.762-03:00  INFO 24420 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:37:50.763-03:00  INFO 24420 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:37:50.768-03:00  INFO 24420 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:37:50.776-03:00  INFO 24420 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 13 ms
2026-11-30T18:37:50.820-03:00  INFO 24420 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.333 seconds (process running for 5.448)
2026-11-30T18:37:51.439-03:00  WARN 24420 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [#ABC]; codes [Pattern.expenseTypeRequest.color,Pattern.color,Pattern.java.lang.String,Pattern]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color],[Ljakarta.validation.constraints.Pattern$Flag;@5a79e98e,^#[0-9A-Fa-f]{6}$]; default message [must match "^#[0-9A-Fa-f]{6}$"]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorHas` - exit 0

```
2026-11-30T18:38:04.823-03:00  INFO 2908 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:38:04.902-03:00  INFO 2908 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:38:04.983-03:00  INFO 2908 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:38:05.797-03:00  INFO 2908 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:38:05.799-03:00  INFO 2908 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:38:05.809-03:00  INFO 2908 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:38:05.819-03:00  INFO 2908 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 19 ms
2026-11-30T18:38:05.871-03:00  INFO 2908 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.27 seconds (process running for 5.394)
2026-11-30T18:38:06.557-03:00  WARN 2908 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [#FF57ZZ]; codes [Pattern.expenseTypeRequest.color,Pattern.color,Pattern.java.lang.String,Pattern]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color],[Ljakarta.validation.constraints.Pattern$Flag;@5df785d1,^#[0-9A-Fa-f]{6}$]; default message [must match "^#[0-9A-Fa-f]{6}$"]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns201_whenColorIsL` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:38:27.815-03:00  INFO 28468 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:38:27.861-03:00  INFO 28468 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:38:27.922-03:00  INFO 28468 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:38:28.772-03:00  INFO 28468 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:38:28.773-03:00  INFO 28468 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:38:28.780-03:00  INFO 28468 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:38:28.790-03:00  INFO 28468 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 17 ms
2026-11-30T18:38:28.841-03:00  INFO 28468 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.515 seconds (process running for 5.668)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_storesNullDescription_w` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:38:42.608-03:00  INFO 10324 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:38:42.647-03:00  INFO 10324 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:38:42.703-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:38:43.498-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:38:43.499-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:38:43.507-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:38:43.516-03:00  INFO 10324 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 17 ms
2026-11-30T18:38:43.573-03:00  INFO 10324 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.256 seconds (process running for 5.381)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_storesNullDescription_w` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:38:56.966-03:00  INFO 33328 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:38:57.015-03:00  INFO 33328 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:38:57.080-03:00  INFO 33328 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:38:57.939-03:00  INFO 33328 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:38:57.940-03:00  INFO 33328 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:38:57.946-03:00  INFO 33328 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:38:57.954-03:00  INFO 33328 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:38:58.016-03:00  INFO 33328 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.123 seconds (process running for 5.181)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns409_whenTitleDup` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:39:12.520-03:00  INFO 13876 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:39:12.563-03:00  INFO 13876 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:39:12.633-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:39:13.427-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:39:13.428-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:39:13.442-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:39:13.452-03:00  INFO 13876 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 24 ms
2026-11-30T18:39:13.503-03:00  INFO 13876 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.445 seconds (process running for 5.586)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#listExpenseTypes_returns200WithAllPersist` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:39:27.542-03:00  INFO 12380 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:39:27.604-03:00  INFO 12380 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:39:27.663-03:00  INFO 12380 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:39:28.400-03:00  INFO 12380 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:39:28.401-03:00  INFO 12380 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:39:28.409-03:00  INFO 12380 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:39:28.417-03:00  INFO 12380 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 15 ms
2026-11-30T18:39:28.467-03:00  INFO 12380 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.141 seconds (process running for 5.201)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#getExpenseType_returns200_whenExists` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:39:47.526-03:00  INFO 30172 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:39:47.621-03:00  INFO 30172 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:39:47.698-03:00  INFO 30172 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:39:48.412-03:00  INFO 30172 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:39:48.413-03:00  INFO 30172 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:39:48.420-03:00  INFO 30172 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:39:48.427-03:00  INFO 30172 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 13 ms
2026-11-30T18:39:48.471-03:00  INFO 30172 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.138 seconds (process running for 5.195)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#getExpenseType_returns404_whenMissing` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:40:06.615-03:00  INFO 7628 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:40:06.742-03:00  INFO 7628 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:40:06.811-03:00  INFO 7628 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:40:07.617-03:00  INFO 7628 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:40:07.617-03:00  INFO 7628 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:40:07.624-03:00  INFO 7628 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:40:07.631-03:00  INFO 7628 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 13 ms
2026-11-30T18:40:07.678-03:00  INFO 7628 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.254 seconds (process running for 5.366)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns200AndPersistsCh` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:40:19.901-03:00  INFO 18556 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:40:19.975-03:00  INFO 18556 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:40:20.101-03:00  INFO 18556 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:40:20.944-03:00  INFO 18556 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:40:20.944-03:00  INFO 18556 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:40:20.954-03:00  INFO 18556 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:40:20.963-03:00  INFO 18556 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 18 ms
2026-11-30T18:40:21.013-03:00  INFO 18556 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.398 seconds (process running for 5.539)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns404_whenIdMissin` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:40:32.679-03:00  INFO 14064 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:40:32.772-03:00  INFO 14064 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:40:32.844-03:00  INFO 14064 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:40:33.545-03:00  INFO 14064 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:40:33.545-03:00  INFO 14064 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:40:33.551-03:00  INFO 14064 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:40:33.559-03:00  INFO 14064 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:40:33.601-03:00  INFO 14064 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.202 seconds (process running for 5.305)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns409_whenTitleDup` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:40:48.674-03:00  INFO 13644 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:40:48.730-03:00  INFO 13644 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:40:48.801-03:00  INFO 13644 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:40:49.528-03:00  INFO 13644 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:40:49.529-03:00  INFO 13644 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:40:49.535-03:00  INFO 13644 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:40:49.542-03:00  INFO 13644 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 13 ms
2026-11-30T18:40:49.595-03:00  INFO 13644 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.063 seconds (process running for 5.169)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_isAccepted_whenKeepingO` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:41:07.648-03:00  INFO 26044 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:41:07.705-03:00  INFO 26044 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:41:07.762-03:00  INFO 26044 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:41:08.463-03:00  INFO 26044 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:41:08.464-03:00  INFO 26044 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:41:08.471-03:00  INFO 26044 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:41:08.478-03:00  INFO 26044 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:41:08.524-03:00  INFO 26044 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.062 seconds (process running for 5.16)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#deleteExpenseType_returns204AndRemovesRec` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:41:21.679-03:00  INFO 20600 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:41:21.718-03:00  INFO 20600 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:41:21.789-03:00  INFO 20600 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:41:22.531-03:00  INFO 20600 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:41:22.533-03:00  INFO 20600 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:41:22.539-03:00  INFO 20600 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:41:22.546-03:00  INFO 20600 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 13 ms
2026-11-30T18:41:22.591-03:00  INFO 20600 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.283 seconds (process running for 5.349)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#deleteExpenseType_returns404_whenIdMissin` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:41:38.237-03:00  INFO 35984 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:41:38.321-03:00  INFO 35984 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:41:38.421-03:00  INFO 35984 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:41:39.272-03:00  INFO 35984 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:41:39.273-03:00  INFO 35984 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:41:39.280-03:00  INFO 35984 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:41:39.287-03:00  INFO 35984 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:41:39.346-03:00  INFO 35984 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.367 seconds (process running for 5.461)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_ignoresClientSuppliedId` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:41:56.613-03:00  INFO 424 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:41:56.665-03:00  INFO 424 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:41:56.751-03:00  INFO 424 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:41:57.582-03:00  INFO 424 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:41:57.582-03:00  INFO 424 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:41:57.589-03:00  INFO 424 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:41:57.597-03:00  INFO 424 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:41:57.648-03:00  INFO 424 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.264 seconds (process running for 5.387)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#expenseTypesTable_rejectsDuplicateTitleAt` - exit 0

```
2026-11-30T18:42:17.626-03:00  INFO 22076 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:42:18.403-03:00  INFO 22076 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:42:18.404-03:00  INFO 22076 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:42:18.415-03:00  INFO 22076 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:42:18.422-03:00  INFO 22076 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 18 ms
2026-11-30T18:42:18.474-03:00  INFO 22076 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 3.966 seconds (process running for 5.049)
2026-11-30T18:42:18.856-03:00  WARN 22076 --- [money-trail-api] [           main] org.hibernate.orm.jdbc.error             : HHH000247: ErrorCode: 0, SQLState: 23505
2026-11-30T18:42:18.858-03:00  WARN 22076 --- [money-trail-api] [           main] org.hibernate.orm.jdbc.error             : ERROR: duplicate key value violates unique constraint "ux_expense_types_title"
  Detalhe: Key (lower(title::text))=(mercado) already exists.
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```
