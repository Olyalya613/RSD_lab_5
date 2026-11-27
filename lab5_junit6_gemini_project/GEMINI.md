# Lab 5 behavior contract

Java 17+ / Maven / JUnit 6.1.3. Start with characterization tests.
Vectors reject any null with IllegalArgumentException("null argument").
equal preserves value order and length; two empty arrays are equal.
scalarMultiplication returns int including multiplication and sum overflow.
Mismatched lengths throw IllegalArgumentException with the exact original message.
concatWords has no delimiter, appends "null" for null elements, and rejects a null varargs array with NPE.
Factorial accepts only n >= 1, returns String and uses BigInteger.
Preserve IllegalArgumentException("zero or negative parameter (" + n + ")").
normalizeWord returns NFC and returns null for null.
Do not change behavior, test expectations or pom.xml to hide regressions.
Review diff and run tests after each step. Mutation is temporary and must not be committed.
