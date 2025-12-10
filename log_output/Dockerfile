# Use a lightweight JDK image
FROM eclipse-temurin:21-jdk

# Set working directory inside the container
WORKDIR /log_output

# Copy your Java file into the container
COPY RandomString.java .

# Compile the Java file
RUN javac RandomString.java

# Run the program
CMD ["java", "RandomString"]