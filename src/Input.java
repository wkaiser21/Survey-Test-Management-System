import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.*;

public class Input {

    public Input() {
        // fill in
    }

    // code used from student repo
    public static boolean isInt(String num){
        try{
            Integer.parseInt(num);
            return true;
        }
        // Not an int
        catch(Exception e){
            return false;
        }
    }

    // code used from student repo
    public static boolean isIntBetweenInclusive(int start, int end, String num){
        if(!isInt(num)) return false;
        int val = Integer.parseInt(num);
        return val >= start && val <= end;
    }

    // code used from student repo
    public static int readIntInRange(int start, int end){
        String failSpeech = "Please enter a valid number between " + start + " - " + end;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
            while(
                    line == null
                            || line.length() <= 0
                            || !isIntBetweenInclusive(start, end, line)
            ){
                System.out.println(failSpeech);
                line = br.readLine();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return Integer.parseInt(line);
    }

    public static String readNonEmptyStringUserPrompt(String  questionType) {
        String failSpeech = "Enter the prompt for your " + questionType + " question:";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
            while(
                    line == null
                            || line.trim().isEmpty()
            ){
                System.out.println(failSpeech);
                line = br.readLine();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return line;
    }

    public static String readNonEmptyString() {
        String failSpeech = "Please enter non-empty text";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
            while(line == null || line.trim().isEmpty()) {
                System.out.println(failSpeech);
                line = br.readLine();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return line;
    }

    public static int readValidIntForAnswerAmount() {
        String failSpeech = "Please enter a valid number greater than zero";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int line = 0;
        try {
            while (true) {
                try {
                    line = Integer.parseInt(br.readLine());
                    if (line > 0) {
                        break;  // Exit the loop if a valid positive integer is entered
                    } else {
                        System.out.println(failSpeech);
                    }
                } catch (NumberFormatException e) {
                    System.out.println(failSpeech);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return line;
    }

    // I referenced geeksforgeeks on how to format date and time: https://www.geeksforgeeks.org/java-time-localdatetime-class-in-java/#
    public static String getCurrentDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss a");
        LocalDateTime now = LocalDateTime.now();
        String dateTimeString = now.format(formatter);
        return dateTimeString;
    }

    public static String readMatchingQuestionCombo() {
        String failSpeech = "Please enter letter and number combination";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
            while(line == null || line.trim().isEmpty() || line.length() != 2 || !Character.isLetter(line.charAt(0)) || !Character.isDigit(line.charAt(1))) {
                System.out.println(failSpeech);
                line = br.readLine();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return line;
    }

    public static String readSingleCharacter() {
        String failSpeech = "Please enter a letter";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
            while(line == null || line.trim().isEmpty() || line.length() != 1 || !Character.isLetter(line.charAt(0))) {
                System.out.println(failSpeech);
                line = br.readLine();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return line;
    }

    public static String readYesOrNo() {
        String failSpeech = "Please enter yes or no";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
            while(line == null || line.trim().isEmpty() || (!line.equalsIgnoreCase("no") && !line.equalsIgnoreCase("yes"))) {
                System.out.println(failSpeech);
                line = br.readLine();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return line;
    }

    public static String readShortAnswerLimit(int characterLimit) {
        String failSpeech = "Please enter a response " + characterLimit + " characters or shorter";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
            while(line == null || line.trim().isEmpty() || line.length() > characterLimit) {
                System.out.println(failSpeech);
                line = br.readLine();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return line;
    }

    public static String readTrueOrFalseCharacter() {
        String failSpeech = "Please enter a response that is a single character 'T' or 'F'";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
            while(line == null || line.trim().isEmpty() || (line.charAt(0) != 'T' && line.charAt(0) != 'F') || line.length() > 1) {
                System.out.println(failSpeech);
                line = br.readLine();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return line;
    }

    public static String readValidDate() {
        String failSpeech = "Please enter a response that is in the form YYYY-MM-DD";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
            // referenced this site to review regular expressions: https://www.w3schools.com/java/java_regex.asp
            while(line == null || line.trim().isEmpty() || !line.matches("\\d{4}-\\d{2}-\\d{2}")) {
                System.out.println(failSpeech);
                line = br.readLine();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return line;

    }

    public void display() {
        // fill in
    }
}
