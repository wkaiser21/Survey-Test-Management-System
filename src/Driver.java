import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Driver implements Serializable {
    private List<Survey> existingSurveys;
    private List<Test> existingTests;

    private Survey loadedSurvey;
    private Test loadedTest;
    private static final long serialVersionUID = 1L;

    public Driver() {
        existingSurveys = new ArrayList<>();
        existingTests = new ArrayList<>();
    }

    public void beginSurveyDriver() {
        System.out.println("\n1) Create a new survey");
        System.out.println("2) Display the current survey");
        System.out.println("3) Load an existing survey");
        System.out.println("4) Save the current survey");
        System.out.println("5) Take the current survey");
        System.out.println("6) Modify the current survey");
        System.out.println("7) Tabulate the current survey");
        System.out.println("8) Return to previous menu\n");
        System.out.println("Please enter a valid number between 1 - 8");

        int enteredNumber = Input.readIntInRange(1,8);

        switch (enteredNumber) {
            case 1:
                String currentTime = Input.getCurrentDateTime();
                currentTime = currentTime.replaceAll(" ", "_");
                currentTime = currentTime.replaceAll(":", "-");
                String surveyName = getName("survey") + "-" + currentTime;
                createSurvey(surveyName);
                beginSurveyDriver();
                break;
            case 2:
                display("survey");
                break;
            case 3:
                load("survey", "saved_surveys");
                break;
            case 4:
                save("survey", "saved_surveys");
                break;
            case 5:
                take("survey");
                break;
            case 6:
                modify("survey");
                break;
            case 7:
                tabulate("survey");
                break;
            case 8:
                Menu menu = new Menu();
                menu.startMenu();
        }
    }

    public void beginTestDriver() {
        System.out.println("\n1) Create a new test");
        System.out.println("2) Display the current Test without correct answers");
        System.out.println("3) Display the current Test with correct answers");
        System.out.println("4) Load an existing test");
        System.out.println("5) Save the current test");
        System.out.println("6) Take the current test");
        System.out.println("7) Modify the current test");
        System.out.println("8) Tabulate the current test");
        System.out.println("9) Grade a test");
        System.out.println("10) Return to the previous menu\n");
        System.out.println("Please enter a valid number between 1 - 10");

        int enteredNumber = Input.readIntInRange(1,10);

        switch (enteredNumber) {
            case 1:
                String currentTime = Input.getCurrentDateTime();
                currentTime = currentTime.replaceAll(" ", "_");
                currentTime = currentTime.replaceAll(":", "-");
                String testName = getName("test") + "-" + currentTime;
                createTest(testName);
                beginTestDriver();
                break;
            case 2:
                display("test");
                break;
            case 3:
                displayWithCorrectAnswers();
                break;
            case 4:
                load("test", "saved_tests");
                break;
            case 5:
                save("test", "saved_tests");
                break;
            case 6:
                take("test");
                break;
            case 7:
                modify("test");
                break;
            case 8:
                tabulate("test");
                break;
            case 9:
                grade();
            case 10:
                Menu menu = new Menu();
                menu.startMenu();
        }
    }

    public void createSurvey(String surveyName) {
        Survey survey = new Survey(surveyName);
        survey.addQuestionsToSurveyOrTest();
        existingSurveys.add(survey);
        loadedSurvey = survey;
    }

    public void createTest(String testName) {
        Test test = new Test(testName);
        test.addQuestionsToSurveyOrTest();
        existingTests.add(test);
        loadedTest = test;
    }

    public void display(String type) {
        if (type.equalsIgnoreCase("survey")) {
            if (loadedSurvey == null) {
                System.out.println("\nYou must have a survey loaded in order to display it.\n");
                beginSurveyDriver();
            } else {
                loadedSurvey.display();
                beginSurveyDriver();
            }
        } else {
            if (loadedTest == null) {
                System.out.println("\nYou must have a test loaded in order to display it.\n");
                beginTestDriver();
            } else {
                loadedTest.display();
                beginTestDriver();
            }
        }
    }

    public void displayWithCorrectAnswers() {
        if (loadedTest == null) {
            System.out.println("\nYou must have a test loaded in order to display it.\n");
            beginTestDriver();
        } else {
            loadedTest.displayWithCorrectAnswers();
            beginTestDriver();
        }
    }

    public void load(String type, String saveDirectory) {
        if (type.equals("survey")) {
            try {
                List<String> allSavedSurveys = FileUtils.getAllFilePathsInDir(saveDirectory);
                if (allSavedSurveys.isEmpty()) {
                    System.out.println("No saved surveys available to load");
                    beginSurveyDriver();
                } else {
                    System.out.println("Please select a file to load:");
                    int i = 1;
                    for (String file : allSavedSurveys) {
                        System.out.println(i + ") " + file);
                        i++;
                    }
                    int surveyIndex = Input.readIntInRange(1, allSavedSurveys.size());
                    surveyIndex--;
                    loadedSurvey = SerializationHelper.deserialize(Survey.class, saveDirectory + File.separator + allSavedSurveys.get(surveyIndex));
                    System.out.println("\nSurvey loaded successfully!\n");
                    beginSurveyDriver();
                }
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
                beginSurveyDriver();
            }
        } else {
            try {
                List<String> allSavedTests = FileUtils.getAllFilePathsInDir(saveDirectory);
                if (allSavedTests.isEmpty()) {
                    System.out.println("No saved tests available to load");
                    beginTestDriver();
                } else {
                    System.out.println("Please select a file to load:");
                    int i = 1;
                    for (String file : allSavedTests) {
                        System.out.println(i + ") " + file);
                        i++;
                    }
                    int surveyIndex = Input.readIntInRange(1, allSavedTests.size());
                    surveyIndex--;
                    loadedTest = SerializationHelper.deserialize(Test.class, saveDirectory + File.separator + allSavedTests.get(surveyIndex));
                    System.out.println("\nTest loaded successfully!\n");
                    beginTestDriver();
                }
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
                beginTestDriver();
            }
        }
    }

    public void save(String type, String saveDirectory) {
        if (type.equals("survey")){
            if (loadedSurvey == null) {
                System.out.println("\nYou must have a survey loaded in order to save it. \n");
                beginSurveyDriver();
            } else {
                SerializationHelper.serialize(Survey.class, loadedSurvey, saveDirectory + File.separator, loadedSurvey.getName() + ".ser");
                System.out.println("\nSurvey saved successfully.\n");
                loadedSurvey.saveResponses("survey");
                beginSurveyDriver();
            }
        } else {
            if (loadedTest == null) {
                System.out.println("\nYou must have a test loaded in order to save it. \n");
                beginTestDriver();
            } else {
                SerializationHelper.serialize(Test.class, loadedTest, saveDirectory + File.separator, loadedTest.getName() + ".ser");
                System.out.println("\nTest saved successfully.\n");
                loadedTest.saveResponses("test");
                beginTestDriver();
            }
        }
    }

    public void modify(String type) {
        if (type.equals("survey")) {
            if (loadedSurvey == null) {
                System.out.println("You must have a survey loaded in order to modify it.\n");
                beginSurveyDriver();
            } else {
                loadedSurvey.modify();
                beginSurveyDriver();
            }
        } else {
            if (loadedTest == null) {
                System.out.println("You must have a test loaded in order to modify it.\n");
                beginTestDriver();
            } else {
                loadedTest.modify();
                beginTestDriver();
            }
        }

    }

    public void take(String type) {
        if (type.equals("survey")) {
            if (loadedSurvey == null) {
                System.out.println("You must have a survey loaded in order to take it.");
                beginSurveyDriver();
            } else {
                loadedSurvey.take();
                save("survey", "saved_surveys");
                beginSurveyDriver();
            }
        } else {
            if (loadedTest == null) {
                System.out.println("You must have a test loaded in order to take it.");
                beginTestDriver();
            } else {
                loadedTest.take();
                save("test", "saved_tests");
                beginTestDriver();
            }
        }
    }

    public void tabulate(String type) {
        if (type.equals("survey")) {
            if (loadedSurvey == null) {
                System.out.println("You must have a survey loaded in order to tabulate it.");
                beginSurveyDriver();
            } else {
                loadedSurvey.tabulate();
                beginSurveyDriver();
            }
        } else {
            if (loadedTest == null) {
                System.out.println("You must have a test loaded in order to tabulate it.");
                beginTestDriver();
            } else {
                loadedTest.tabulate();
                beginTestDriver();
            }
        }
    }

    public void grade() {
        loadedTest = getTestToGrade("saved_tests");
        loadedTest.grade();
        beginTestDriver();
    }

    public String getName(String type) {
        System.out.println("Please enter the name of your new " + type);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = "z";
        try{
            line = br.readLine();
        }
        catch(IOException e){
            e.printStackTrace();
        }
        return line;
    }

    public Test getTestToGrade(String saveDirectory) {
        Test testToGrade = null;
        try {
            List<String> allSavedTests = FileUtils.getAllFilePathsInDir(saveDirectory);
            if (allSavedTests.isEmpty()) {
                System.out.println("\nNo saved tests available to load");
                beginTestDriver();
            } else {
                System.out.println("\nSelect an existing test to grade:");
                int i = 1;
                for (String file : allSavedTests) {
                    System.out.println(i + ") " + file);
                    i++;
                }
                System.out.println();
                int surveyIndex = Input.readIntInRange(1, allSavedTests.size());
                surveyIndex--;
                testToGrade = SerializationHelper.deserialize(Test.class, saveDirectory + File.separator + allSavedTests.get(surveyIndex));
            }
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            beginTestDriver();
        }
        return testToGrade;
    }
}
