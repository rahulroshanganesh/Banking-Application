import java.io.File;

public class StartAllServices {
    public static void main(String[] args) throws Exception{
        String[] paths = {
                "C:\\Users\\Rahul Roshan G\\Downloads\\BankingApplication\\BankingApplication\\eureka-server",
                "C:\\Users\\Rahul Roshan G\\Downloads\\BankingApplication\\BankingApplication\\api-gateway",
                "C:\\Users\\Rahul Roshan G\\Downloads\\BankingApplication\\BankingApplication\\account-service",
                "C:\\Users\\Rahul Roshan G\\Downloads\\BankingApplication\\BankingApplication\\transaction-service",
        };
        for(String path : paths){
            // ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", "gradlew bootRun")
            ProcessBuilder builder = new ProcessBuilder( "cmd.exe", "/c", "start cmd.exe /k gradlew bootRun")
                            .directory(new File(path))
                            .inheritIO();
            Process p = builder.start();
        }
    }
}
