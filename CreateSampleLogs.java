package MediumLevelFileHandlingProblem;

import java.io.IOException;
import java.nio.file.*;

public class CreateSampleLogs {
    private static String fileContent ="""
    2026-12-31 08:01:12 | INFO  | UserService | User login successful: user101
    2026-12-31 08:02:45 | WARN  | PaymentService | Slow response time: 1450ms
    2026-12-31 08:03:10 | ERROR | PaymentService | Transaction failed: Insufficient funds
    2026-12-31 08:05:00 | INFO  | OrderService | Order #5521 placed
    2026-12-31 08:06:33 | ERROR | DatabaseService | Connection timeout after 5000ms
    2026-12-31 08:08:19 | ERROR | AuthService | Invalid token signature
            """; 

    public static void generateLogs(String filePath){
        try{
            Path path = Paths.get(filePath);
            Files.writeString(path, fileContent, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }
        catch(IOException e){
            System.out.println("Catch in CreateSampleLogs: "+ e.getMessage());
        }
    }
}
