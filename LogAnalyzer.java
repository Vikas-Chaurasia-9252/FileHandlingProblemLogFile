package MediumLevelFileHandlingProblem;

public class LogAnalyzer {
    private static final String LOG_FILE_PATH = "MediumLevelFileHandlingProblem\\app.log";
    private static final String ERROR_REPORT_PATH="MediumLevelFileHandlingProblem\\error_report.txt";
    public static void main(String[] args) {
        CreateSampleLogs.generateLogs(LOG_FILE_PATH);
         GenerateErrorReport.generateErrorReport(LOG_FILE_PATH, ERROR_REPORT_PATH);
        // GenerateErrorReport.appendSummary();
        // GenerateErrorReport.printReport();
    }
    
}
