# expense-type proofs

**HEAD**: 09d8132
**Tree**: clean
**Shell**: C:/Program Files/Git\bin\bash.exe
**Result**: 57 pass, 0 fail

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
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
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
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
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
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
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
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeServiceTest#delete_removesType_whenExists` - exit 0

```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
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
18:08:46.299 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:08:46.575 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:08:46.578 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:08:46.582 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleBlank` - exit 0

```
18:08:54.691 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:08:54.994 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:08:54.996 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:08:54.999 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:08:55.275 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value []; codes [NotBlank.expenseTypeRequest.title,NotBlank.title,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title]]; default message [must not be blank]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleTooLong` - exit 0

```
18:09:03.930 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:09:04.208 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:09:04.209 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:09:04.213 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:09:04.467 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value [aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa]; codes [Size.expenseTypeRequest.title,Size.title,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title],100,0]; default message [size must be between 0 and 100]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201_whenTitleIsExactly1` - exit 0

```
18:09:13.419 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:09:13.704 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:09:13.706 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:09:13.710 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 3 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenTitleIs101Chars` - exit 0

```
18:09:22.612 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:09:22.878 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:09:22.879 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:09:22.883 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:09:23.112 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value [aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa]; codes [Size.expenseTypeRequest.title,Size.title,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title],100,0]; default message [size must be between 0 and 100]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenDescriptionTooL` - exit 0

```
18:09:32.073 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:09:32.358 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:09:32.360 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:09:32.363 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:09:32.586 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'description': rejected value [ddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd]; codes [Size.expenseTypeRequest.description,Size.description,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.description,description]; arguments []; default message [description],500,0]; default message [size must be between 0 and 500]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201_whenDescriptionIsEx` - exit 0

```
18:09:42.458 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:09:42.738 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:09:42.740 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:09:42.743 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 1 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenDescriptionIs50` - exit 0

```
18:09:53.345 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:09:53.612 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:09:53.613 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:09:53.616 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:09:53.845 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'description': rejected value [ddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd]; codes [Size.expenseTypeRequest.description,Size.description,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.description,description]; arguments []; default message [description],500,0]; default message [size must be between 0 and 500]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithNullDescription_` - exit 0

```
18:10:10.575 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:10:10.877 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:10:10.879 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:10:10.883 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns201WithNullDescription_` - exit 0

```
18:10:19.992 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:10:20.273 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:10:20.274 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:10:20.278 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenColorMissing` - exit 0

```
18:10:29.278 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:10:29.583 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:10:29.585 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:10:29.589 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:10:29.840 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [null]; codes [NotBlank.expenseTypeRequest.color,NotBlank.color,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color]]; default message [must not be blank]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns400_whenColorMalformed` - exit 0

```
18:10:43.351 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:10:43.630 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:10:43.632 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:10:43.635 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
18:10:43.900 [main] WARN org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver -- Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [FF5733]; codes [Pattern.expenseTypeRequest.color,Pattern.color,Pattern.java.lang.String,Pattern]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color],[Ljakarta.validation.constraints.Pattern$Flag;@65859b44,^#[0-9A-Fa-f]{6}$]; default message [must match "^#[0-9A-Fa-f]{6}$"]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#createType_returns409_whenServiceThrowsDu` - exit 0

```
18:10:53.962 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:10:54.240 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:10:54.241 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:10:54.245 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#listTypes_returns200WithAllTypes_whenServ` - exit 0

```
18:11:03.010 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:11:03.295 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:11:03.297 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:11:03.300 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#listTypes_returns200WithEmptyArray_whenNo` - exit 0

```
18:11:14.722 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:11:14.998 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:11:14.999 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:11:15.003 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#getType_returns200WithBody_whenExists` - exit 0

```
18:11:23.316 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:11:23.588 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:11:23.590 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:11:23.593 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#getType_returns404_whenServiceThrowsNotFo` - exit 0

```
18:11:35.258 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:11:35.543 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:11:35.544 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:11:35.548 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 3 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns200WithUpdatedBody_when` - exit 0

```
18:11:45.202 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:11:45.494 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:11:45.496 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:11:45.499 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns404_whenServiceThrowsNo` - exit 0

```
18:11:53.554 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:11:53.843 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:11:53.846 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:11:53.849 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 1 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#updateType_returns409_whenServiceThrowsDu` - exit 0

```
18:12:06.586 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:12:06.860 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:12:06.862 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:12:06.865 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#deleteType_returns204_whenServiceSucceeds` - exit 0

```
18:12:16.150 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:12:16.451 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:12:16.453 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:12:16.457 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeControllerTest#deleteType_returns404_whenServiceThrowsNo` - exit 0

```
18:12:33.566 [main] INFO org.hibernate.validator.internal.util.Version -- HV000001: Hibernate Validator 9.1.6.Final
18:12:33.840 [main] INFO org.springframework.mock.web.MockServletContext -- Initializing Spring TestDispatcherServlet ''
18:12:33.841 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Initializing Servlet ''
18:12:33.844 [main] INFO org.springframework.test.web.servlet.TestDispatcherServlet -- Completed initialization in 2 ms
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_persistsAndReturns201Wi` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:12:49.396-03:00  INFO 35172 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:12:49.453-03:00  INFO 35172 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:12:49.535-03:00  INFO 35172 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:12:50.504-03:00  INFO 35172 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:12:50.505-03:00  INFO 35172 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:12:50.514-03:00  INFO 35172 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:12:50.523-03:00  INFO 35172 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 17 ms
2026-11-30T18:12:50.590-03:00  INFO 35172 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.95 seconds (process running for 6.108)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleBla` - exit 0

```
2026-11-30T18:13:06.480-03:00  INFO 21848 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:13:06.549-03:00  INFO 21848 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:13:06.613-03:00  INFO 21848 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:13:07.455-03:00  INFO 21848 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:13:07.456-03:00  INFO 21848 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:13:07.462-03:00  INFO 21848 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:13:07.473-03:00  INFO 21848 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 17 ms
2026-11-30T18:13:07.523-03:00  INFO 21848 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.302 seconds (process running for 5.47)
2026-11-30T18:13:08.161-03:00  WARN 21848 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value []; codes [NotBlank.expenseTypeRequest.title,NotBlank.title,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title]]; default message [must not be blank]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenTitleExc` - exit 0

```
2026-11-30T18:13:21.664-03:00  INFO 31516 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:13:21.730-03:00  INFO 31516 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:13:21.823-03:00  INFO 31516 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:13:22.576-03:00  INFO 31516 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:13:22.577-03:00  INFO 31516 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:13:22.585-03:00  INFO 31516 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:13:22.596-03:00  INFO 31516 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 19 ms
2026-11-30T18:13:22.644-03:00  INFO 31516 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.439 seconds (process running for 5.538)
2026-11-30T18:13:23.289-03:00  WARN 31516 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'title': rejected value [aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa]; codes [Size.expenseTypeRequest.title,Size.title,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.title,title]; arguments []; default message [title],100,0]; default message [size must be between 0 and 100]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenDescript` - exit 0

```
2026-11-30T18:13:37.964-03:00  INFO 25812 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:13:38.024-03:00  INFO 25812 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:13:38.092-03:00  INFO 25812 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:13:39.021-03:00  INFO 25812 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:13:39.022-03:00  INFO 25812 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:13:39.033-03:00  INFO 25812 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:13:39.042-03:00  INFO 25812 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 20 ms
2026-11-30T18:13:39.095-03:00  INFO 25812 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.34 seconds (process running for 5.412)
2026-11-30T18:13:39.751-03:00  WARN 25812 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'description': rejected value [aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa]; codes [Size.expenseTypeRequest.description,Size.description,Size.java.lang.String,Size]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.description,description]; arguments []; default message [description],500,0]; default message [size must be between 0 and 500]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorMis` - exit 0

```
2026-11-30T18:13:56.444-03:00  INFO 15368 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:13:56.551-03:00  INFO 15368 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:13:56.619-03:00  INFO 15368 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:13:57.440-03:00  INFO 15368 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:13:57.441-03:00  INFO 15368 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:13:57.449-03:00  INFO 15368 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:13:57.459-03:00  INFO 15368 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 18 ms
2026-11-30T18:13:57.522-03:00  INFO 15368 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.32 seconds (process running for 5.452)
2026-11-30T18:13:58.193-03:00  WARN 15368 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [FF5733]; codes [Pattern.expenseTypeRequest.color,Pattern.color,Pattern.java.lang.String,Pattern]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color],[Ljakarta.validation.constraints.Pattern$Flag;@7c556af2,^#[0-9A-Fa-f]{6}$]; default message [must match "^#[0-9A-Fa-f]{6}$"]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorIsS` - exit 0

```
2026-11-30T18:14:16.453-03:00  INFO 19616 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:14:16.585-03:00  INFO 19616 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:14:16.681-03:00  INFO 19616 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:14:17.455-03:00  INFO 19616 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:14:17.456-03:00  INFO 19616 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:14:17.464-03:00  INFO 19616 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:14:17.473-03:00  INFO 19616 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 17 ms
2026-11-30T18:14:17.538-03:00  INFO 19616 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.335 seconds (process running for 5.444)
2026-11-30T18:14:18.250-03:00  WARN 19616 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [#ABC]; codes [Pattern.expenseTypeRequest.color,Pattern.color,Pattern.java.lang.String,Pattern]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color],[Ljakarta.validation.constraints.Pattern$Flag;@59606589,^#[0-9A-Fa-f]{6}$]; default message [must match "^#[0-9A-Fa-f]{6}$"]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns400_whenColorHas` - exit 0

```
2026-11-30T18:14:32.218-03:00  INFO 9236 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:14:32.263-03:00  INFO 9236 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:14:32.324-03:00  INFO 9236 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:14:33.123-03:00  INFO 9236 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:14:33.124-03:00  INFO 9236 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:14:33.130-03:00  INFO 9236 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:14:33.139-03:00  INFO 9236 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 15 ms
2026-11-30T18:14:33.198-03:00  INFO 9236 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.239 seconds (process running for 5.463)
2026-11-30T18:14:33.828-03:00  WARN 9236 --- [money-trail-api] [           main] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<com.moneytrail.api.expensetype.dto.ExpenseTypeResponse> com.moneytrail.api.expensetype.ExpenseTypeController.create(com.moneytrail.api.expensetype.dto.ExpenseTypeRequest): [Field error in object 'expenseTypeRequest' on field 'color': rejected value [#FF57ZZ]; codes [Pattern.expenseTypeRequest.color,Pattern.color,Pattern.java.lang.String,Pattern]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [expenseTypeRequest.color,color]; arguments []; default message [color],[Ljakarta.validation.constraints.Pattern$Flag;@36c222ef,^#[0-9A-Fa-f]{6}$]; default message [must match "^#[0-9A-Fa-f]{6}$"]] ]
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns201_whenColorIsL` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:14:46.395-03:00  INFO 18628 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:14:46.456-03:00  INFO 18628 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:14:46.516-03:00  INFO 18628 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:14:47.262-03:00  INFO 18628 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:14:47.263-03:00  INFO 18628 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:14:47.270-03:00  INFO 18628 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:14:47.278-03:00  INFO 18628 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 15 ms
2026-11-30T18:14:47.324-03:00  INFO 18628 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.053 seconds (process running for 5.174)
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
2026-11-30T18:15:13.353-03:00  INFO 34636 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:15:13.408-03:00  INFO 34636 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:15:13.475-03:00  INFO 34636 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:15:14.300-03:00  INFO 34636 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:15:14.301-03:00  INFO 34636 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:15:14.312-03:00  INFO 34636 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:15:14.321-03:00  INFO 34636 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 19 ms
2026-11-30T18:15:14.368-03:00  INFO 34636 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.055 seconds (process running for 5.12)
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
2026-11-30T18:15:26.293-03:00  INFO 30220 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:15:26.340-03:00  INFO 30220 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:15:26.401-03:00  INFO 30220 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:15:27.355-03:00  INFO 30220 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:15:27.356-03:00  INFO 30220 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:15:27.362-03:00  INFO 30220 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:15:27.369-03:00  INFO 30220 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 13 ms
2026-11-30T18:15:27.419-03:00  INFO 30220 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.23 seconds (process running for 5.3)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#createExpenseType_returns409_whenTitleDup` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:15:46.659-03:00  INFO 31756 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:15:46.725-03:00  INFO 31756 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:15:46.808-03:00  INFO 31756 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:15:47.694-03:00  INFO 31756 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:15:47.695-03:00  INFO 31756 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:15:47.702-03:00  INFO 31756 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:15:47.710-03:00  INFO 31756 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 15 ms
2026-11-30T18:15:47.756-03:00  INFO 31756 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.419 seconds (process running for 5.562)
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
2026-11-30T18:16:06.389-03:00  INFO 15400 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:16:06.438-03:00  INFO 15400 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:16:06.511-03:00  INFO 15400 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:16:07.285-03:00  INFO 15400 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:16:07.286-03:00  INFO 15400 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:16:07.294-03:00  INFO 15400 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:16:07.302-03:00  INFO 15400 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 16 ms
2026-11-30T18:16:07.344-03:00  INFO 15400 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.095 seconds (process running for 5.193)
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
2026-11-30T18:16:25.430-03:00  INFO 34264 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:16:25.503-03:00  INFO 34264 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:16:25.562-03:00  INFO 34264 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:16:26.257-03:00  INFO 34264 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:16:26.258-03:00  INFO 34264 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:16:26.264-03:00  INFO 34264 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:16:26.272-03:00  INFO 34264 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:16:26.312-03:00  INFO 34264 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 3.966 seconds (process running for 5.122)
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
2026-11-30T18:16:42.426-03:00  INFO 32552 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:16:42.527-03:00  INFO 32552 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:16:42.614-03:00  INFO 32552 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:16:43.358-03:00  INFO 32552 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:16:43.358-03:00  INFO 32552 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:16:43.375-03:00  INFO 32552 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:16:43.382-03:00  INFO 32552 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 15 ms
2026-11-30T18:16:43.436-03:00  INFO 32552 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.157 seconds (process running for 5.354)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#updateExpenseType_returns200AndPersistsCh` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:16:56.542-03:00  INFO 32536 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:16:56.592-03:00  INFO 32536 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:16:56.657-03:00  INFO 32536 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:16:57.460-03:00  INFO 32536 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:16:57.461-03:00  INFO 32536 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:16:57.469-03:00  INFO 32536 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:16:57.478-03:00  INFO 32536 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 17 ms
2026-11-30T18:16:57.550-03:00  INFO 32536 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.211 seconds (process running for 5.304)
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
2026-11-30T18:17:10.563-03:00  INFO 23512 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:17:10.624-03:00  INFO 23512 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:17:10.723-03:00  INFO 23512 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:17:11.589-03:00  INFO 23512 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:17:11.590-03:00  INFO 23512 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:17:11.597-03:00  INFO 23512 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:17:11.606-03:00  INFO 23512 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 16 ms
2026-11-30T18:17:11.655-03:00  INFO 23512 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.381 seconds (process running for 5.487)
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
2026-11-30T18:17:26.327-03:00  INFO 22496 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:17:26.394-03:00  INFO 22496 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:17:26.451-03:00  INFO 22496 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:17:27.260-03:00  INFO 22496 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:17:27.260-03:00  INFO 22496 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:17:27.267-03:00  INFO 22496 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:17:27.274-03:00  INFO 22496 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 13 ms
2026-11-30T18:17:27.316-03:00  INFO 22496 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.068 seconds (process running for 5.098)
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
2026-11-30T18:17:47.057-03:00  INFO 28544 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:17:47.114-03:00  INFO 28544 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:17:47.174-03:00  INFO 28544 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:17:47.975-03:00  INFO 28544 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:17:47.975-03:00  INFO 28544 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:17:47.982-03:00  INFO 28544 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:17:47.990-03:00  INFO 28544 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:17:48.044-03:00  INFO 28544 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.271 seconds (process running for 5.436)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```

`./mvnw -q test -DfailIfNoTests=true -Dtest=ExpenseTypeAcceptanceTest#deleteExpenseType_returns204AndRemovesRec` - exit 0

```
	Maximum pool size: undefined/unknown
2026-11-30T18:18:02.336-03:00  INFO 20848 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:18:02.387-03:00  INFO 20848 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:18:02.441-03:00  INFO 20848 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:18:03.186-03:00  INFO 20848 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:18:03.186-03:00  INFO 20848 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:18:03.193-03:00  INFO 20848 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:18:03.201-03:00  INFO 20848 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 13 ms
2026-11-30T18:18:03.249-03:00  INFO 20848 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.088 seconds (process running for 5.21)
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
2026-11-30T18:18:16.595-03:00  INFO 5620 --- [money-trail-api] [           main] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-11-30T18:18:16.642-03:00  INFO 5620 --- [money-trail-api] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-11-30T18:18:16.703-03:00  INFO 5620 --- [money-trail-api] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-11-30T18:18:17.436-03:00  INFO 5620 --- [money-trail-api] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-11-30T18:18:17.436-03:00  INFO 5620 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-11-30T18:18:17.442-03:00  INFO 5620 --- [money-trail-api] [           main] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 2 endpoints beneath base path '/actuator'
2026-11-30T18:18:17.450-03:00  INFO 5620 --- [money-trail-api] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 14 ms
2026-11-30T18:18:17.492-03:00  INFO 5620 --- [money-trail-api] [           main] c.m.a.e.ExpenseTypeAcceptanceTest        : Started ExpenseTypeAcceptanceTest in 4.193 seconds (process running for 5.262)
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3
Java HotSpot(TM) 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
WARNING: A Java agent has been loaded dynamically (C:\Users\joaob\.m2\repository\net\bytebuddy\byte-buddy-agent\1.18.17\byte-buddy-agent-1.18.17.jar)
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```
