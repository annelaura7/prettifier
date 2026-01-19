PicoCli
Maven
 dependency:

<dependency>
    <groupId>info.picocli</groupId>
    <artifactId>picocli</artifactId>
    <version>4.7.5</version>
</dependency>
 Example with Picocli
```java
import picocli.commandline.Command;
import picocli.commandline.Option;
import picocli.commandline.CommandLine;

@Command(name = "hello", description = "Prints a greeting")
class HelloCommand implements Runnable {
    @Option(names = {"-n", "--name"}, description = "The name to greet")
    String name = "World";

    public void run() {
        System.out.println("Hello, " + name + "!");
    }

    public static void main(String[] args) {
        new CommandLine(new HelloCommand()).execute(args);
    }
}
```
CLI subcommands
```java
@Command(name = "app", subcommands = {AddCommand.class, RemoveCommand.class})
class App {}

@Command(name = "add", description = "Add an item")
class AddCommand implements Runnable {
    @Option(names = {"-i", "--item"}, required = true)
    String item;

    public void run() {
        System.out.println("Added: " + item);
    }
}

@Command(name = "remove", description = "Remove an item")
class RemoveCommand implements Runnable {
    @Option(names = {"-i", "--item"}, required = true)
    String item;

    public void run() {
        System.out.println("Removed: " + item);
    }
}
```
SLF4J + Logback
Maven dependency:

```xml
<dependency>
    <groupId>org.slf4j</groupId>
    <artifactId>slf4j-api</artifactId>
    <version>2.0.9</version>
</dependency>
<dependency>
    <groupId>ch.qos.logback</groupId>
    <artifactId>logback-classic</artifactId>
    <version>1.4.11</version>
</dependency>
```

Example with SLF4J + Logback:

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MyApp {
    private static final Logger logger = LoggerFactory.getLogger(MyApp.class);

    public static void main(String[] args) {
        logger.info("Application started");
        logger.debug("Debug message");
        logger.warn("Warning message");
        logger.error("Error message");
    }
}
```

logback.xml configuration:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<configuration>
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder>
            <pattern>%d{HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>
    
    <root level="INFO">
        <appender-ref ref="CONSOLE" />
    </root>
</configuration>
```
JUnit5
Maven dependency:

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.9.3</version>
    <scope>test</scope>
</dependency>
```

Example with JUnit5:

```java
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Tests")
class CalculatorTest {
    @Test
    @DisplayName("Should add two numbers correctly")
    void testAddition() {
        assertEquals(4, 2 + 2);
    }

    @Test
    void testSubtraction() {
        assertEquals(0, 2 - 2);
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> {
            int result = 1 / 0;
        });
    }
}
```
## Fat JAR

Maven plugin configuration:

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-assembly-plugin</artifactId>
    <version>3.6.0</version>
    <executions>
        <execution>
            <phase>package</phase>
            <goals>
                <goal>single</goal>
            </goals>
            <configuration>
                <archive>
                    <manifest>
                        <mainClass>com.example.Main</mainClass>
                    </manifest>
                </archive>
                <descriptorRefs>
                    <descriptorRef>jar-with-dependencies</descriptorRef>
                </descriptorRefs>
            </configuration>
        </execution>
    </executions>
</plugin>
```

Build the fat JAR:

```bash
mvn clean package
```

Run the fat JAR:

```bash
java -jar target/app-1.0-SNAPSHOT-jar-with-dependencies.jar
```
native executable
## Native Executable

Maven dependency for GraalVM Native Image:

```xml
<dependency>
    <groupId>org.graalvm.nativeimage</groupId>
    <artifactId>native-image</artifactId>
    <version>22.3.0</version>
</dependency>
```

Build the native executable:

```bash
mvn clean package -Pnative
```

Run the native executable:

```bash
./target/app-1.0-SNAPSHOT
## Good CLI

A well-designed CLI application should include:

- **Clear command structure** - Use subcommands for related operations
- **Helpful options** - Provide both short and long option names
- **Proper logging** - Track application behavior and errors
- **Comprehensive testing** - Validate all commands and edge cases
- **Single executable** - Package as a fat JAR or native executable for easy distribution
- **Error handling** - Graceful failure with meaningful messages
- **Documentation** - Include usage examples and descriptions
CLI library (Picocli)
 is a popular Java library for building command-line applications. It simplifies the creation of CLI tools with minimal boilerplate code and provides features like automatic help generation, tab completion, and parameter validation.