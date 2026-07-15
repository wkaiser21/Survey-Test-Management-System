public class ValidDate extends Question {

  private static final long serialVersionUID = 1L;
  
  public ValidDate() {
  }

  @Override
  public void display() {
    System.out.println(questionPrompt);
    System.out.println("A date should be entered in the following format: YYYY-MM-DD");
  }

  @Override
  public String takeResponse() {
    return Input.readValidDate();
  }
}
