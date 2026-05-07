## PS 7 - Run Instructions

### Prerequisites
- Java JDK 8+ installed
- Command prompt or PowerShell

### Files
- CalculatorService.java
- CalculatorPublisher.java
- CalculatorClient.java

### Steps (from scratch)
1. Open a terminal in this folder:

	`c:\Users\nehul\OneDrive\Documents\Practical\LP V (DS)\PS 7`

2. Compile the service and publisher:

	`javac CalculatorService.java CalculatorPublisher.java`

3. Generate server-side artifacts (wsgen):

	`wsgen -keep -cp . CalculatorService`

4. Start the server (publisher) in Terminal 1:

	`java CalculatorPublisher`

5. Generate client stubs from the WSDL (wsimport):

	`wsimport -keep -verbose http://localhost:8080/CalculatorService?wsdl`

6. Compile the client (including generated sources):

	`javac CalculatorClient.java`

7. Start the client in Terminal 2:

	`java CalculatorClient`

### Notes
- Keep the publisher running while the client is used.
