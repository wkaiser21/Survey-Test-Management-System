public class ShortAnswer extends Essay {

  private int characterLimit;
  private static final long serialVersionUID = 1L;
  
  public ShortAnswer() {
  }
  
  public int getCharacterLimit() {
    return characterLimit;
  }
  
  public void setCharacterLimit(int newLimit) {
    characterLimit = newLimit;
  }

  @Override
  public String takeResponse() {
    System.out.println("Response should be kept to " + characterLimit + " characters maximum");
    return Input.readShortAnswerLimit(characterLimit);
  }

}
