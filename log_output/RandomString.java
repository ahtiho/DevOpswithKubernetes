import java.util.UUID;
import java.time.Instant;

public class RandomString {
    public static void main(String[] args) throws InterruptedException {
        String randomString = UUID.randomUUID().toString();

        while (true) {
            System.out.println(Instant.now().toString() + ": " + randomString);
            Thread.sleep(5000); // wait 5 seconds
        }
    }
}