import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ResponseCorrectAnswer implements Serializable {
  private String userResponse;
  private List<String> correctAnswers;
  private static final long serialVersionUID = 1L;
  private List<String> responses;
  
  public ResponseCorrectAnswer() {
    responses = new ArrayList<>();
    correctAnswers = new ArrayList<>();
  }
  
  public String getUserResponse() {
    return userResponse;
  }

  public void setUserResponse(String newUserResponse) {
    userResponse = newUserResponse;
  }

  public List<String> getCorrectAnswers() {
    return correctAnswers;
  }

  public void addCorrectAnswer(String answer) {
    correctAnswers.add(answer);
  }

  public void setCorrectAnswers(List<String> newCorrectAnswers) {
    correctAnswers = newCorrectAnswers;
  }

  public List<String> getResponses() {
    return responses;
  }

  public void addToResponses(String newResponse) {
    responses.add(newResponse);
  }
  
  public void display() {
    System.out.println(userResponse);
  }

}
