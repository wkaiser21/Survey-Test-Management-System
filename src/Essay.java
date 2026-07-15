public class Essay extends Question {

  private static final long serialVersionUID = 1L;
  
  public Essay() {
  }

  @Override
  public void display() {
    System.out.println(questionPrompt + "\n");
  }

}