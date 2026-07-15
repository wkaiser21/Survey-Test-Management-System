import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Question implements Serializable {

  protected List<ResponseCorrectAnswer> userResponses;
  protected String questionPrompt;
  protected int questionNumber;
  protected int expectedAnswerAmount = 1;
  private static final long serialVersionUID = 1L;

  protected String questionType = "";
  
  public Question() {
    userResponses = new ArrayList<>();
  }

  public List<ResponseCorrectAnswer> getUserResponses() {
    return userResponses;
  }
  
  public String getQuestionPrompt() {
    return questionPrompt;
  }

  public String getQuestionType() {
    return questionType;
  }

  public void setQuestionType(String type) {
    questionType = type;
  }

  public void setQuestionPrompt(String newPrompt) {
    questionPrompt = newPrompt;
  }
  
  public int getQuestionNumber() {
    return questionNumber;
  }

  public int getExpectedAnswerAmount() {
    return expectedAnswerAmount;
  }

  public void setExpectedAnswerAmount(int amount) {
    expectedAnswerAmount = amount;
  }

  public void addUserResponse(ResponseCorrectAnswer userResponse) {
    userResponses.add(userResponse);
  }
  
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
  }

  public void modifyCorrectAnswer() {
    System.out.println();
  }
  
  public void display() {
    System.out.println(questionPrompt);
  }

  public String takeResponse() {
    return Input.readNonEmptyString();
  }
}