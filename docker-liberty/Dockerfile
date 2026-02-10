FROM ibmcom/websphere-liberty:kernel-java11

# Accept the license via env when running
ENV LICENSE=accept

# Copy server configuration
COPY liberty/server.xml /opt/ibm/wlp/usr/servers/defaultServer/server.xml

# Copy any JDBC driver jars and dropins (WAR)
COPY docker-liberty/lib/ /opt/ibm/wlp/lib/
COPY docker-liberty/dropins/ /opt/ibm/wlp/usr/servers/defaultServer/dropins/

# Expose standard Liberty ports
EXPOSE 9080 9443

# Start the default server
CMD ["/opt/ibm/wlp/bin/server", "run", "defaultServer"]
