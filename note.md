1. Install a JDK (Java Development Kit)
VS Code cannot run Java without a JDK.

Recommended JDK for Windows:

Microsoft Build of OpenJDK 17 (MSI Installer)
Download:
https://learn.microsoft.com/en-us/java/openjdk/download 

Install it normally:
Next → Next → Finish

After installation, open a new terminal and test:

Code
java -version
javac -version
Both commands should work.

✅ 2. Install Java Extension Pack in VS Code
In VS Code:

Open Extensions (Ctrl + Shift + X)

Search: Extension Pack for Java

Install it

This pack includes:

Java language support

Debugger

IntelliSense

Project creation tools

Maven/Gradle support

✅ 3. Point VS Code to your JDK (if needed)
If VS Code shows:

Install New JDK

You must set the JDK path manually.

Find your JDK folder, usually:

Code
C:\Program Files\Java\jdk-17
or whatever version you installed.

Then open:

VS Code → Settings → search “Java: Home” → Edit in settings.json

Add:

json
"java.jdt.ls.java.home": "C:\\Program Files\\Java\\jdk-17"
(Use double backslashes.)

Restart VS Code.

✅ 4. Create Your First Java File
Create a file:

Main.java

Paste:

java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Java!");
    }
}
You should see a Run button above main.

✅ 5. Create a Full Java Project
Press:

Code
Ctrl + Shift + P
Choose:

Code
Java: Create Java Project
Select:

No build tools (simple beginner project)

VS Code creates:

Code
src/
  App.java
Run using the green Run button.