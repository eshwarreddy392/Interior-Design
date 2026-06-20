FROM eclipse-temurin:21-jdk AS build

WORKDIR /app
COPY src/ src/

# Compile Java sources with the servlet API on the classpath
RUN mkdir -p build/classes && \
    find src/main/java -name "*.java" > sources.txt && \
    javac -cp "src/main/webapp/WEB-INF/lib/*" \
          -d build/classes \
          @sources.txt

FROM tomcat:10.1-jdk21-temurin

# Remove default Tomcat apps
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy web application structure
COPY --from=build /app/src/main/webapp/ /usr/local/tomcat/webapps/ROOT/
COPY --from=build /app/build/classes/ /usr/local/tomcat/webapps/ROOT/WEB-INF/classes/

# Railway provides PORT env var; configure Tomcat to use it
RUN sed -i 's/port="8080"/port="${PORT}"/' /usr/local/tomcat/conf/server.xml

ENV PORT=8080
EXPOSE ${PORT}

CMD ["catalina.sh", "run"]
