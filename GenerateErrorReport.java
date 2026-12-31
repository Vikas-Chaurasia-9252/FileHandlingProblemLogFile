package MediumLevelFileHandlingProblem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;


public class GenerateErrorReport {
    private static int INFO_COUNT;
    private static int ERROR_COUNT;
    private static int WARNING_COUNT;
     public static void generateErrorReport(String appLogFilePath, String errorReportFilePath){
        try {

            Path path = Paths.get(appLogFilePath);
            BufferedReader bf = Files.newBufferedReader(path); 
            String line;
            while((line = bf.readLine())!=null){
                String logLevel= line.contains("ERROR") ? "ERROR" : (line.contains("WARNING") ? "WARNING" : "INFO");
                switch(logLevel){
                    case "INFO" : INFO_COUNT++;
                    break;
                    case "WARNING" : WARNING_COUNT++;
                    break;
                    case "ERROR" : ERROR_COUNT++;
                    
                    appendErrorSummary(line, errorReportFilePath);
                    break;
                    default: System.out.println("Something is Wrong");
                }
                
            }
            
        } catch (IOException e) {
            System.out.println("Catch in GenerateErrorReport: "+ e.getMessage());
        }
    }

    public static void appendSummary(){
        
    }

    public static void printReport(){

    }

    private static void appendErrorSummary(String line, String filePath){
        String[] splitLine = line.split("\\|");
        String messageToBeAppend  = "["+splitLine[0].trim()+"]"+" | "+splitLine[2].trim()+" - "+splitLine[3].trim()+System.lineSeparator();
        try {
            Path path = Paths.get(filePath);
            Files.writeString(path, messageToBeAppend, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Catch in GenerateErrorReport while updating error report: "+ e.getMessage());
        }

    }
    
}
