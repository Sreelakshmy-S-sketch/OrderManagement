# OrderApp — Java WAR example

This project is a 3-tier Java web application (JSP/Servlet UI, JAX-RS backend, Service layer, JDBC DAO) that stores orders in PostgreSQL and is packaged as a WAR for IBM WebSphere Liberty.

Quick commands:

Build:
```bash
mvn clean package
```

WAR location:
```
target/orderapp.war
```

Deploy to Liberty (example server `defaultServer`):
```bash
# copy WAR to dropins directory
cp target/orderapp.war ~/wlp/usr/servers/defaultServer/dropins/
# start server
~/wlp/bin/server start defaultServer
```

Notes:
- The PostgreSQL JDBC driver is declared as `provided` — place the driver jar in Liberty's shared resources and reference it in `server.xml` as shown in the main guide.
- JNDI datasource name used by the app is `jdbc/OrderDB`.