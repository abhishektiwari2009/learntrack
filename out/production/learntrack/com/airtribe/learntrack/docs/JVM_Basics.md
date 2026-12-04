1. What is JDK, JRE, JVM?

JDK: java development toolkit, has all the tools to create, compile, debug and run java applications. it contains JRE (which contains JVM) and other developer tools like java compiler,debugger, jar, javadoc.

JRE: Java Runtime Environment, it is a package which is needed to run the java program on any device.  It contains JVM and other java libraries like java.lang, java.util etc. 
End user who doesnt wants to write, debug code, can only have JRE to run existing java program/code.

JVM: its the execution engine which runs the java program.
it takes compiled java byte code (.class files) and converts it into machine specific code that your computer hardware can understand. 


2. What is bytecode?
java compiler takes .java files and converts that into .class files.
when we write javac Filename.java , this triggers the compiler to take the instructions and convert it in to byte code and put it to .class file. Now this file is used as input to JVM

3. What does “write once, run anywhere” mean (1–2 short paragraphs) ?

   you can write code once and run it across different operating systems or devices without rewriting or recompiling it for each one. Java pulls this off by compiling source code into platform-neutral bytecode, which any device with a compatible Java Virtual Machine (JVM) can then execute.


