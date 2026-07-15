import java.util.ArrayList;
import java.util.List;

public class Matching extends Question {

  protected List<String> leftSideAnswerChoices;
  protected List<String> rightSideAnswerChoices;
  private int numberOfPairs;

  private static final long serialVersionUID = 1L;
  
  public Matching() {
    this.leftSideAnswerChoices = new ArrayList<>();
    this.rightSideAnswerChoices = new ArrayList<>();
  }

  public List<String> getLeftSideAnswerChoices() {
    return leftSideAnswerChoices;
  }

  public void addLeftSideAnswerChoice(String choice) {
    leftSideAnswerChoices.add(choice);
  }

  public List<String> getRightSideAnswerChoices() {
    return rightSideAnswerChoices;
  }

  public void addRightSideAnswerChoice(String choice) {
    rightSideAnswerChoices.add(choice);
  }

  public int getNumberOfPairs() {
    return numberOfPairs;
  }

  public void setNumberOfPairs(int number) {
    numberOfPairs = number;
  }

  @Override
  public void modifyQuestion() {
    System.out.println("\n" + getQuestionPrompt());
    System.out.println("Do you wish to modify the prompt?");
    String userChoice = Input.readYesOrNo();
    if (userChoice.equalsIgnoreCase("yes")) {
      System.out.println("Enter a new prompt:");
      String newPrompt = Input.readNonEmptyStringUserPrompt(getQuestionType());
      setQuestionPrompt(newPrompt);
      System.out.println("Your prompt has been updated!");
    } else {
      System.out.println("No prompt change was made");
    }

    System.out.println("\nDo you wish to modify any of the left side answer choices, yes or no?");
    String leftChoiceResponse = Input.readYesOrNo();
    if (leftChoiceResponse.equalsIgnoreCase("yes")) {
      boolean userLeftSideContinue = true;
      while (userLeftSideContinue) {
        int choiceNumber = 0;
        for (String answerChoice : leftSideAnswerChoices) {
          choiceNumber++;
          System.out.println(choiceNumber + ") " + answerChoice);
        }
        System.out.println("Enter the number corresponding to it.");
        int userNumberChoice = Input.readIntInRange(1, choiceNumber);
        System.out.println("Enter the new answer choice.");
        String newChoice = Input.readNonEmptyString();
        leftSideAnswerChoices.set(userNumberChoice - 1, newChoice);
        System.out.println("Successfully updated the answer choice!");
        System.out.println("Do you wish to modify anymore left side answer choices?");
        String continueChoice = Input.readYesOrNo();
        if (continueChoice.equalsIgnoreCase("no")) {
          userLeftSideContinue = false;
        }
      }
    } else {
      System.out.println("No left side changes made");
    }

    System.out.println("\nDo you wish to modify any of the right side answer choices, yes or no?");
    String rightChoiceResponse = Input.readYesOrNo();
    if (rightChoiceResponse.equalsIgnoreCase("yes")) {
      boolean userRightSideContinue = true;
      while (userRightSideContinue) {
        int choiceNumber = 0;
        for (String answerChoice : rightSideAnswerChoices) {
          choiceNumber++;
          System.out.println(choiceNumber + ") " + answerChoice);
        }
        System.out.println("Enter the number corresponding to it.");
        int userNumberChoice = Input.readIntInRange(1, choiceNumber);
        System.out.println("Enter the new answer choice.");
        String newChoice = Input.readNonEmptyString();
        rightSideAnswerChoices.set(userNumberChoice - 1, newChoice);
        System.out.println("Successfully updated the answer choice!");
        System.out.println("Do you wish to modify anymore right side answer choices?");
        String continueChoice = Input.readYesOrNo();
        if (continueChoice.equalsIgnoreCase("no")) {
          userRightSideContinue = false;
        }
      }
    } else {
      System.out.println("No right side changes made");
    }
  }

  /*
   referenced this page to see how to format my string to have a fixed amount of padding between left and right column so that right side is always aligned:
   https://stackoverflow.com/questions/13475388/generate-fixed-length-strings-filled-with-whitespaces
   */
  @Override
  public void display() {
    System.out.println(questionPrompt);
    char letterChoice = 'A';
    int i = 1;
    int rightOptionIndex = 0;
    for (String answerChoice : leftSideAnswerChoices) {
      System.out.printf("%s) %-15s   %s) %s%n", letterChoice, answerChoice, i, rightSideAnswerChoices.get(rightOptionIndex));
      letterChoice++;
      i++;
      rightOptionIndex++;
    }
  }

  @Override
  public String takeResponse() {
    List<String> allUserResponses = new ArrayList<>();
    String finalResponse;
    System.out.println("Each response should be a letter and number combo such as A1");
    for (int i = 0; i < numberOfPairs; i++) {
      String userResponse = Input.readMatchingQuestionCombo();
      allUserResponses.add(userResponse);
    }
    finalResponse = String.join(", ", allUserResponses);
    return finalResponse;
  }


}
