import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class LoginGuard {
    public static void main(String[] args) {    

        File logFile = new File("../logs/auth_log.txt");

        try {
        int successfulLogins = 0;
        int failedLogins = 0;
        Scanner input = new Scanner(logFile);
        HashMap<String,Integer> 
        failedAttempts = new HashMap<>();
        HashMap<String, Integer>
        failedIps = new HashMap<>();
        HashMap<String, ArrayList<String>>
        failedTimestamps = new HashMap<>();
        HashMap<String, Integer>
        successfulAttempts = new HashMap<>();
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
                String username = parts[2];
                successfulAttempts.put(username, successfulAttempts.getOrDefault(username, 0) + 1);
            }
            if(line.contains("LOGIN_FAILURE")) {
                failedLogins++;
                String username = parts[2];
                String timeStamp = parts[0];
                failedAttempts.put(username,failedAttempts.getOrDefault(username, 0)+ 1);
                String ipAddress = parts[3];
                failedIps.put(ipAddress,failedIps.getOrDefault(ipAddress, 0)+ 1);
                if(!failedTimestamps.containsKey(username)) {
                    ArrayList<String> timestamp = new ArrayList<>();
                    failedTimestamps.put(username, timestamp);
                }
                failedTimestamps.get(username).add(timeStamp);
            }
        
        }
        printLoginReport(successfulLogins, failedLogins);

        printSuccessfulLogins(successfulAttempts); 

        printFailedLogins(failedAttempts); 

        printSecurityAlerts(failedAttempts, failedTimestamps);

        printFailedIps(failedIps);

        printSuspiciousIps(failedIps);

        printFailedTimeline(failedTimestamps);

        printRiskAnalysis(failedAttempts);

        }
        catch(FileNotFoundException e) {
            System.out.println("Log file not found");
        }

        
        
        
    }

    public static void printLoginReport(int successfulLogins, int failedLogins) {

        System.out.println("========================================");
        System.out.println("              LOGIN REPORT");
        System.out.println("========================================");

        System.out.println("Successful Logins: " + successfulLogins);
        System.out.println("Failed Logins: " + failedLogins);
        System.out.println();

    }

    public static void printSuccessfulLogins(HashMap<String, Integer> successfulAttempts) {
        System.out.println("========================================");
        System.out.println("      SUCCESSFUL LOGIN ACTIVITY");
        System.out.println("========================================");

        for(String user: successfulAttempts.keySet()) {
            System.out.println(user + ": "+ successfulAttempts.get(user));
        }
        System.out.println("");

    }

    public static void printFailedLogins(HashMap<String, Integer> failedAttempts){
        System.out.println("========================================");
        System.out.println("         FAILED LOGIN ATTEMPTS");
        System.out.println("========================================");

        for(String user: failedAttempts.keySet()) {
            System.out.println(user + ": "+ failedAttempts.get(user));
        }
        System.out.println();
    }

    public static void printSecurityAlerts(HashMap<String, Integer> failedAttempts, HashMap<String, ArrayList<String>> failedTimestamps){
        System.out.println("========================================");
        System.out.println("          SECURITY ALERTS");
        System.out.println("========================================");

        for(String user: failedAttempts.keySet()) {
            if(failedAttempts.get(user) >= 5){
                System.out.println("[HIGH RISK] Possible brute-force attack detected");
                System.out.println("User            : " + user);
                System.out.println("Failed Attempts : " + failedAttempts.get(user));
                System.out.println("First Attempt   : " + failedTimestamps.get(user).get(0));
                System.out.println("Last Attempt    : " + failedTimestamps.get(user).get(failedTimestamps.get(user).size()-1));
                System.out.println("----------------------------------------");
            }
        }
        System.out.println();
    }

    public static void printFailedIps(HashMap<String, Integer> failedIps) {
        System.out.println("========================================");
        System.out.println("        FAILED ATTEMPTS BY IP");
        System.out.println("========================================");

        for(String ip: failedIps.keySet()) {
            System.out.println(ip + ": " + failedIps.get(ip));

        }
        System.out.println("");
    }

    public static void printSuspiciousIps(HashMap<String,Integer> failedIps){
        System.out.println("========================================");
        System.out.println("       SUSPICIOUS IP ADDRESSES");
        System.out.println("========================================");
        for(String ip: failedIps.keySet()) {
            if(failedIps.get(ip) >= 5) {
                System.out.println("[HIGH RISK]: Possible attack from IP " + ip);
            }
        }
        System.out.println();
    }

    public static void printFailedTimeline(HashMap<String, ArrayList<String>> failedTimestamps){
        System.out.println("========================================");
        System.out.println("        FAILED LOGIN TIMELINE");
        System.out.println("========================================");

        for(String user: failedTimestamps.keySet()) {
            System.out.println("----------------------------------------");
            System.out.println("User: " + user);
            for(String timestamp: failedTimestamps.get(user)) {
                System.out.println(timestamp);
            }
            System.out.println();

        }
    }

    public static void printRiskAnalysis(HashMap<String, Integer> failedAttempts){
        System.out.println("========================================");
        System.out.println("        USER RISK ASSESSMENT");
        System.out.println("========================================");
        System.out.println();

        for(String user: failedAttempts.keySet()) {
            int failures = failedAttempts.get(user);
            if(failures <= 2) {
                System.out.println("User            : " + user);
                System.out.println("Failed Attempts : " + failures);
                System.out.println("Risk Level      : LOW");
                System.out.println("----------------------------------------");
            }
            else if(failures <= 4) {
                System.out.println("User            : " + user);
                System.out.println("Failed Attempts : " + failures);
                System.out.println("Risk Level      : MEDIUM");
                System.out.println("----------------------------------------");
            }
            else{
                System.out.println("User            : " + user);
                System.out.println("Failed Attempts : " + failures);
                System.out.println("Risk Level      : HIGH");
                System.out.println("----------------------------------------");
            
            }
            System.out.println();
        } 
    }
}