import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ResponseSet implements Serializable {

    private List<ResponseCorrectAnswer> responses;
    private String name;
    private static final long serialVersionUID = 1L;

    public ResponseSet() {
        responses = new ArrayList<>();
    }

    public void addResponse(ResponseCorrectAnswer response) {
        responses.add(response);
    }

    public List<ResponseCorrectAnswer> getResponses() {
        return responses;
    }

    public void display() {
        int i = 1;
        for (ResponseCorrectAnswer response : responses) {
            System.out.println("\nResponse#" + i + ":");
            response.display();
            i++;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }
}
