import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class LoginGuard {
    public static void main(String[] args) {       
        System.out.println("LoginGuard start..");

        File logFile = new File("../logs/auth_log.txt");

        try {
        int successfulLogins = 0;
        int failedLogins = 0;
        Scanner input = new Scanner(logFile);
        HashMap<String,Integer> 
        failedAttempts = new HashMap<>();
        HashMap<String, Integer>
        failedIps = new HashMap<>();
        while(input.hasNextLine()) {
            String line = input.nextLine();
            if(line.isEmpty()){
                continue;
            }
            String[] parts = line.split(" ");
            if(parts.length < 4) {
                continue;
            }
            if(line.contains("LOGIN_SUCCESS")){
                successfulLogins++;
            }
            if(line.contains("LOGIN_FAILURE")) {
                failedLogins++;
                String username = parts[2];
                failedAttempts.put(username,failedAttempts.getOrDefault(username, 0)+ 1);
                String ipAddress = parts[3];
                failedIps.put(ipAddress,failedIps.getOrDefault(ipAddress, 0)+ 1);
            }
        
        }
        System.out.println("==========");
        System.out.println("LOGIN REPORT");
        System.out.println("==========");
        System.out.println(("Successful Logins: ")+ successfulLogins);
        System.out.println(("Failed Logins: ") + failedLogins);
        System.out.println();

        System.out.println("Failed Attempts:");
        for(String user: failedAttempts.keySet()) {
            System.out.println(user + ": "+ failedAttempts.get(user));
        }
        System.out.println();
        System.out.println("=== Security Alerts ====");

        for(String user: failedAttempts.keySet()) {
            if(failedAttempts.get(user) >= 5){
                System.out.println("WARNING: Possible brute-force attack detected for user " + user);
            }
        }
        System.out.println();
        System.out.println("Failed Attempts by IP:");

        for(String ip: failedIps.keySet()) {
            System.out.println(ip + ": " + failedIps.get(ip));

        }
        System.out.println("");
        System.out.println("=== Suspicious IP Addresses ===");
        for(String ip: failedIps.keySet()) {
            if(failedIps.get(ip) >= 5) {
                System.out.println("WARNING: Possible attack from IP " + ip);
            }
        }
        }
        catch(FileNotFoundException e) {
            System.out.println("Log file not found");
        }

        
        
        
    }
}