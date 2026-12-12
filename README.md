# Order Management

Java 17 Maven multi-module project.

- `order-domain`: Order, OrderItem, OrderStatus, domain events, JUnit tests.
- `order-application`: use case, application service, output ports.
- `order-adapters`: in-memory repository, console notification, system time.
- `order-bootstrap`: executable Main class.
- `docs`: architecture decision records.

Build/test from root: `mvn clean verify`

Run: `mvn -f .\\order-bootstrap\\pom.xml compile org.codehaus.mojo:exec-maven-plugin:3.8.0:java "-Dexec.mainClass=com.robtech.order.bootstrap.Main"`

Implemented rules: draft is initial state; only a non-empty draft can be confirmed; quantity must be positive; cancelled orders cannot be paid; paid orders cannot return to draft; totals use immutable item prices and quantities.

The sample uses in-memory storage; records are not retained after the program exits.
