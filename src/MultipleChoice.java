import java.util.ArrayList;
import java.util.List;

public class MultipleChoice extends Question {

  protected List<String> answerChoices;
  private static final long serialVersionUID = 1L;
  
  public MultipleChoice() {
    this.answerChoices = new ArrayList<>();
  }

  public List<String> getAnswerChoices() {
    return answerChoices;
  }

  public void addAnswerChoice(String choice) {
    answerChoices.add(choice);
  }

  public void setAnswerChoices(List<String> newChoices) {
    answerChoices = newChoices;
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

    System.out.println("\nDo you wish to modify any of the answer choices, yes or no?");
    String choiceResponse = Input.readYesOrNo();
    if (choiceResponse.equalsIgnoreCase("yes")) {
      boolean userContinue = true;
      while (userContinue) {
        int choiceNumber = 0;
        char choiceLetter = 'A';
        for (String answerChoice : answerChoices) {
          choiceNumber++;
          System.out.println(choiceLetter + ") " + answerChoice);
          choiceLetter++;
        }
        System.out.println("Enter the number corresponding to it.");
        int userNumberChoice = Input.readIntInRange(1, choiceNumber);
        System.out.println("Enter the new answer choice.");
        String newChoice = Input.readNonEmptyString();
        answerChoices.set(userNumberChoice - 1, newChoice);
        System.out.println("Successfully updated the answer choice!");
        System.out.println("Do you wish to modify anymore answer choices?");
        String continueChoice = Input.readYesOrNo();
        if (continueChoice.equalsIgnoreCase("no")) {
          userContinue = false;
        }
      }
    } else {
      System.out.println("No changes made");
    }
  }

  @Override
  public void display() {
    System.out.println(questionPrompt);
    char letterChoice = 'A';
    for (String answerChoice : answerChoices) {
      System.out.println("   " + letterChoice + ") " + answerChoice);
      letterChoice++;
    }
  }

  @Override
  public String takeResponse() {
    System.out.println("Each response should be a single letter corresponding to the answer you want to select");
    return Input.readSingleCharacter();
  }

}