public class CsvError {
    private final int lineNumber;
    private final String reason;
    private final String rawData;

    public CsvError(int lineNumber, String reason, String rawData){
        this.lineNumber = lineNumber;
        this.reason = reason;
        this.rawData = rawData;
    }

    public int getLineNumber(){
        return lineNumber;
    }
    public String getReason(){
        return reason;
    }
    public String getRawData(){
        return rawData;
    }

    @Override

    public String toString(){
        return "CsvError{" +
                "lineNumber=" + lineNumber +
                ", reason='" + reason + '\'' +
                ", rawData='" + rawData + '\'' +
                '}';
    }

}
