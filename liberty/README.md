Liberty setup notes
-------------------

1. Where to place the PostgreSQL JDBC driver JAR

- Recommended production location (shared resources):

  Copy the Postgres JAR (e.g. `postgresql-42.6.0.jar`) to Liberty's shared resources directory, then set the `shared.resource.dir` variable or use the default `${wlp}/usr/shared/resources`.

  Example path (Liberty installed in `~/wlp`):

  ~/wlp/usr/shared/resources/postgresql-42.6.0.jar

- Alternative: put the jar inside the server lib directory:

  ~/wlp/usr/servers/defaultServer/lib/postgresql-42.6.0.jar

2. server.xml excerpt

See `server.xml` in this directory. The key points:

- `<library>` uses `<fileset dir="${shared.resource.dir}" includes="postgresql-*.jar"/>` to include the driver jar(s).
- `<jdbcDriver>` references the library and exposes `org.postgresql.ds.PGSimpleDataSource`.
- `<dataSource id="OrderDB" jndiName="jdbc/OrderDB" ...>` configures the DB connection for `orderdb` with user `order_user` and password `order_pass`.

3. Deploy WAR

- Copy `target/orderapp.war` to the server `dropins` folder to auto-deploy:

  cp target/orderapp.war ~/wlp/usr/servers/defaultServer/dropins/

4. Start server

  ~/wlp/bin/server start defaultServer

5. Logs

  Tail logs to verify deployment:

  tail -f ~/wlp/usr/servers/defaultServer/logs/messages.log
