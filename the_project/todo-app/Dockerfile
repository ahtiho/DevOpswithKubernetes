# Use a lightweight JDK image
FROM eclipse-temurin:21-jdk

# Set working directory inside the container
WORKDIR /todo-app

# Copy your Java file into the container
COPY TodoApp.java .

# Compile the Java file
RUN javac TodoApp.java

# Run the program
CMD ["java", "TodoApp"]