import java.rmi.*;
import java.util.Scanner;

public class Client{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            String serverURL = "rmi://localhost/Server";
            ServerIntf serInt = (ServerIntf) Naming.lookup(serverURL);

            // change the things to input and output according to the problem statement

            System.out.println("Enter num1: ");
            double num1 = sc.nextDouble();

            System.out.println("Enter num2: ");
            double num2 = sc.nextDouble();

            System.out.println("Answer from Server: " + serInt.Addition(num1, num2));
        }
        catch(Exception e){
            System.out.println("Exception at Server: " + e.getMessage());
        }
    }
}

// javac *.java
// rmiregistry
// java Server
// java Client

// Got it—you want **exact steps in VS Code**, not generic terminal talk. I’ll walk you through it cleanly.

// ---

// # 🧠 Setup Overview

// You will use:

// * **VS Code on Machine A → Server**
// * **VS Code on Machine B → Client**

// ---

// # 🖥️ MACHINE A (SERVER) — VS CODE

// ---

// ## ✅ Step 1: Open folder in VS Code

// Put these files in one folder:

// * `Server.java` 
// * `ServerImpl.java` 
// * `ServerIntf.java` 

// Open that folder in VS Code.

// ---

// ## ✅ Step 2: Open terminal in VS Code

// 👉 Top menu:

// ```
// Terminal → New Terminal
// ```

// ---

// ## ✅ Step 3: Compile

// ```bash
// javac *.java
// ```

// ---

// ## ✅ Step 4: Start RMI Registry (IMPORTANT)

// 👉 Open a **NEW terminal tab** (don’t reuse same one)

// ```bash
// rmiregistry
// ```

// ⚠️ Keep this running

// ---

// ## ✅ Step 5: Get your IP

// In another terminal:

// ```bash
// ipconfig
// ```

// Look for:

// ```text
// IPv4 Address: 192.168.x.x
// ```

// ---

// ## ✅ Step 6: Run server

// ```bash
// java -Djava.rmi.server.hostname=192.168.x.x Server
// ```

// 👉 Replace with your actual IP

// ---

// ---

// # 💻 MACHINE B (CLIENT) — VS CODE

// ---

// ## ✅ Step 1: Copy files

// Only copy:

// * `Client.java` 
// * `ServerIntf.java`

// ---

// ## ✅ Step 2: MODIFY CLIENT (CRUCIAL)

// Open `Client.java` and change:

// ```java
// String serverURL = "rmi://localhost/Server";
// ```

// 👉 to:

// ```java
// String serverURL = "rmi://192.168.x.x/Server";
// ```

// 👉 (same IP from server machine)

// ---

// ## ✅ Step 3: Compile

// ```bash
// javac *.java
// ```

// ---

// ## ✅ Step 4: Run client

// ```bash
// java Client
// ```

// ---

// # 🔁 What happens now

// ```text
// Client (VS Code B)
//         ↓
// connects to IP
//         ↓
// Server (VS Code A)
//         ↓
// executes Addition
//         ↓
// returns result
// ```

// ---