public class TrueFalse extends MultipleChoice {

  private static final long serialVersionUID = 1L;
  
  public TrueFalse() {
    answerChoices.add("T");
    answerChoices.add("F");
  }

  @Override
  public void display() {
    System.out.println(questionPrompt);
    System.out.println("T/F");
  }

  @Override
  public void modifyQuestion() {
    System.out.println(getQuestionPrompt());
    System.out.println("Do you wish to modify the prompt?");
    String userChoice = Input.readYesOrNo();
    if (userChoice.equalsIgnoreCase("yes")) {
      System.out.println("Enter a new prompt:");
      String newPrompt = Input.readNonEmptyStringUserPrompt(getQuestionType());
      setQuestionPrompt(newPrompt);
    } else {
      System.out.println("No prompt change was made");
    }
  }

  @Override
  public String takeResponse() {
    return Input.readTrueOrFalseCharacter();
  }
}
