RUNNING INSTRUCTIONS

Requirements:
- Java JDK 11 or newer installed.
- No external libraries required.

Compile:
From project root directory (where 'src' folder is located):
javac -d out $(find src -name "*.java")

Run:
java -cp out com.univ.attendance.ui.MainApp

If using Windows PowerShell, use appropriate find/forfiles commands or compile via an IDE (IntelliJ/Eclipse/NetBeans):
- Create a Java project and import src folder as source root,
- Then run com.univ.attendance.ui.MainApp

GitHub:
- Create repo, push entire project folder. Include README and RUNNING.md.
