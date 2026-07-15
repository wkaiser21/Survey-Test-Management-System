import java.io.File;
import java.io.Serializable;
import java.util.*;

public class Survey implements Serializable {
  
  protected String name;
  protected List<Question> questions;
  protected List<ResponseCorrectAnswer> responses;
  protected List<ResponseSet> responseSets;

  protected ResponseSet responseSet;

  protected int questionCount = 0;
  protected int responseSetCounter = 0;
  private static final long serialVersionUID = 1L;

  public Survey(String newName) {
    this.name = newName;
    questions = new ArrayList<>();
    responses = new ArrayList<>();
    responseSets = new ArrayList<>();
    responseSet = new ResponseSet();
  }
  
  public String getName() {
    return name;
  }

  public void setName(String newName) {
    name = newName;
  }
  
  public List<Question> getQuestions() {
    return questions;
  }
  
  public List<ResponseCorrectAnswer> getResponses() {
    return responses;
  }

  public void addResponse(ResponseCorrectAnswer newResponse) {
    responses.add(newResponse);
  }
  
  public void addQuestionsToSurveyOrTest() {
    System.out.println("How many questions would you like to make?");
    int questionAmount = Input.readIntInRange(1, 99);
    for (int i = 0; i < questionAmount; i++) {
      System.out.println("\n1) Add a new T/F question");
      System.out.println("2) Add a new multiple-choice question");
      System.out.println("3) Add a new short answer question");
      System.out.println("4) Add a new essay question");
      System.out.println("5) Add a new date question");
      System.out.println("6) Add a new matching question\n");
      System.out.println("Please enter a valid number between 1 - 6");

      int enteredNumber = Input.readIntInRange(1, 6);

      switch (enteredNumber) {
        case 1:
          createTrueFalse();
          break;
        case 2:
          createMultipleChoice();
          break;
        case 3:
          createShortAnswer();
          break;
        case 4:
          createEssay();
          break;
        case 5:
          createValidDate();
          break;
        case 6:
          createMatching();
          break;
      }
    }
  }

  public void modify() {
    display();
    System.out.println("What question do you wish to modify?");
    int questionCount = questions.size();
    int index = Input.readIntInRange(1, questionCount);
    Question questionToModify = questions.get(index - 1);
    questionToModify.modifyQuestion();
  }
  
  public void take() {
    int i = 1;
    ResponseSet responseSet = new ResponseSet();
    for (Question question : questions) {
      System.out.println("\n" + i + ") ");
      question.display();
      i++;
      System.out.println("This question accepts " + question.getExpectedAnswerAmount() + " response(s)");
      ResponseCorrectAnswer response = new ResponseCorrectAnswer();
      for (int j = 1; j <= question.getExpectedAnswerAmount(); j++) {
        System.out.println("Response #" + j + ":");
        String newUserResponse = question.takeResponse();
        response.addToResponses(newUserResponse);
      }
      responseSet.addResponse(response);
      question.addUserResponse(response);
    }
    responseSetCounter++;
    responseSet.setName(name + " - " + "Response " + responseSetCounter);
    responseSets.add(responseSet);
  }

  public void display() {
    int i = 1;
    for (Question question : questions) {
      System.out.println("\n" + i + ") ");
      question.display();
      i++;
    }
  }

  public void createTrueFalse() {
    TrueFalse trueFalse = new TrueFalse();
    trueFalse.setQuestionType("True/False");
    System.out.println("Enter the prompt for your True/False question:");
    String questionPrompt = Input.readNonEmptyStringUserPrompt(trueFalse.getQuestionType());
    trueFalse.setQuestionPrompt(questionPrompt);
    questions.add(trueFalse);
    questionCount++;
  }

  public void createMultipleChoice() {
    MultipleChoice multipleChoice = new MultipleChoice();
    multipleChoice.setQuestionType("multiple-choice");
    System.out.println("Enter the prompt for your multiple-choice question:");
    String questionPrompt = Input.readNonEmptyStringUserPrompt(multipleChoice.getQuestionType());
    multipleChoice.setQuestionPrompt(questionPrompt);
    System.out.println("Enter the number of choices for your multiple-choice question.");
    int choiceAmount = Input.readIntInRange(1,20);
    for (int i = 1; i <= choiceAmount; i++) {
      System.out.println("Enter choice #" + i);
      String choice = Input.readNonEmptyString();
      multipleChoice.addAnswerChoice(choice);
    }
    System.out.println("Enter the number of answers allowed for this question.");
    int expectedAnswerAmount = Input.readValidIntForAnswerAmount();
    multipleChoice.setExpectedAnswerAmount(expectedAnswerAmount);
    questions.add(multipleChoice);
    questionCount++;
  }

  public void createShortAnswer() {
    ShortAnswer shortAnswer = new ShortAnswer();
    shortAnswer.setQuestionType("short-answer");
    System.out.println("Enter the prompt for your short-answer question:");
    String questionPrompt = Input.readNonEmptyStringUserPrompt(shortAnswer.getQuestionType());
    shortAnswer.setQuestionPrompt(questionPrompt);
    System.out.println("Enter the number of answers allowed for this question.");
    int expectedAnswerAmount = Input.readValidIntForAnswerAmount();
    shortAnswer.setExpectedAnswerAmount(expectedAnswerAmount);
    System.out.println("What would you like the character limit to be for an answer?");
    int charLimit = Input.readIntInRange(1, 20);
    shortAnswer.setCharacterLimit(charLimit);
    questions.add(shortAnswer);
    questionCount++;
  }

  public void createEssay() {
    Essay essay = new Essay();
    essay.setQuestionType("essay");
    System.out.println("Enter the prompt for your essay question:");
    String questionPrompt = Input.readNonEmptyStringUserPrompt(essay.getQuestionType());
    essay.setQuestionPrompt(questionPrompt);
    System.out.println("Enter the number of answers allowed for this question.");
    int expectedAnswerAmount = Input.readValidIntForAnswerAmount();
    essay.setExpectedAnswerAmount(expectedAnswerAmount);
    questions.add(essay);
    questionCount++;
  }

  public void createValidDate() {
    ValidDate validDate = new ValidDate();
    validDate.setQuestionType("date");
    System.out.println("Enter the prompt for your date question:");
    String questionPrompt = Input.readNonEmptyStringUserPrompt(validDate.getQuestionType());
    validDate.setQuestionPrompt(questionPrompt);
    System.out.println("Enter the number of answers allowed for this question.");
    int expectedAnswerAmount = Input.readValidIntForAnswerAmount();
    validDate.setExpectedAnswerAmount(expectedAnswerAmount);
    questions.add(validDate);
    questionCount++;
  }

  public void createMatching() {
    Matching matching = new Matching();
    matching.setQuestionType("matching");
    System.out.println("Enter the prompt for your matching question:");
    String questionPrompt = Input.readNonEmptyStringUserPrompt(matching.getQuestionType());
    matching.setQuestionPrompt(questionPrompt);
    System.out.println("Enter the number of pairs for your matching choices.");
    int choiceAmount = Input.readIntInRange(1,10);
    matching.setNumberOfPairs(choiceAmount);
    char questionLetter = 'A';
    for (int i = 1; i <= choiceAmount; i++) {
      System.out.println("Enter left side choice " + questionLetter);
      String choice = Input.readNonEmptyString();
      matching.addLeftSideAnswerChoice(choice);
      questionLetter++;
    }
    for (int i = 1; i <= choiceAmount; i++) {
      System.out.println("Enter right side choice #" + i);
      String choice = Input.readNonEmptyString();
      matching.addRightSideAnswerChoice(choice);
    }
    questions.add(matching);
    questionCount++;
  }

  public void tabulate() {
    for (Question question : questions) {
      List<ResponseCorrectAnswer> userResponses = question.getUserResponses();
      String questionType = question.getQuestionType();
      System.out.println("\nQuestion: " + question.getQuestionPrompt());
      switch (questionType) {
        case "True/False":
          tabulateTrueFalse(userResponses, (TrueFalse) question);
          break;
        case "multiple-choice":
          tabulateMC(userResponses, (MultipleChoice) question);
          break;
        case "short-answer":
          tabulateShortAnswer(userResponses, (ShortAnswer) question);
          break;
        case "essay":
          tabulateEssay(userResponses, (Essay) question);
          break;
        case "date":
          tabulateValidDate(userResponses, (ValidDate) question);
          break;
        case "matching":
          tabulateMatching(userResponses, (Matching) question);
          break;
      }
    }
  }

  public void tabulateTrueFalse(List<ResponseCorrectAnswer> userResponses, TrueFalse question) {
    System.out.println("\nResponses:");
    int trueCount = 0;
    int falseCount = 0;
    for (ResponseCorrectAnswer responseCorrectAnswer : userResponses) {
      System.out.println(responseCorrectAnswer.getResponses().get(0));
      if (responseCorrectAnswer.getResponses().get(0).equalsIgnoreCase("T")) {
        trueCount++;
      } else {
        falseCount++;
      }
    }
    System.out.println("\nTabulation:");
    System.out.println(question.getQuestionPrompt());
    System.out.println("True: " + trueCount);
    System.out.println("False: " + falseCount);
  }

  public void tabulateMC(List<ResponseCorrectAnswer> userResponses, MultipleChoice question) {
    List<String> allAnswerChoices = question.getAnswerChoices();
    Map<String, Integer> answerChoicesWithCount = new HashMap<>();
    char choiceLetter = 'A';

    for (String answerChoice : allAnswerChoices) {
      System.out.print(choiceLetter + ") " + answerChoice + "   ");
      answerChoicesWithCount.putIfAbsent(choiceLetter + "", 0);

      choiceLetter++;
    }

    System.out.println();
    System.out.println("\nResponses:");

    for (ResponseCorrectAnswer responseCorrectAnswer : userResponses) {
      String userResponseString = String.join(",", responseCorrectAnswer.getResponses());
      System.out.println(userResponseString);

      for (String response : responseCorrectAnswer.getResponses()) {
        answerChoicesWithCount.put(response, answerChoicesWithCount.get(response) + 1);
      }
    }

    System.out.println("\nTabulation:");
    System.out.println(question.getQuestionPrompt());
    for (String letterChoice : answerChoicesWithCount.keySet()) {
      System.out.println(letterChoice + ": " + answerChoicesWithCount.get(letterChoice));
    }
  }

  public void tabulateShortAnswer(List<ResponseCorrectAnswer> userResponses, ShortAnswer question) {
    Map<String, Integer> responsesWithCount = new HashMap<>();

    System.out.println("\nResponses:");
    for (ResponseCorrectAnswer responseCorrectAnswer : userResponses) {
      String userResponseString = String.join(",", responseCorrectAnswer.getResponses());
      System.out.println(userResponseString);

      for (String response : responseCorrectAnswer.getResponses()) {
        responsesWithCount.putIfAbsent(response, 0);
      }

      for (String response : responseCorrectAnswer.getResponses()) {
        responsesWithCount.put(response, responsesWithCount.get(response) + 1);
      }
    }

    System.out.println("\nTabulation:");
    System.out.println(question.getQuestionPrompt());
    for (String userResponse : responsesWithCount.keySet()) {
      System.out.println(userResponse + ": " + responsesWithCount.get(userResponse));
    }
  }

  public void tabulateEssay(List<ResponseCorrectAnswer> userResponses, Essay question) {
    System.out.println("\nResponses:");
    for (ResponseCorrectAnswer responseCorrectAnswer : userResponses) {
      for (String response : responseCorrectAnswer.getResponses()) {
        System.out.println(response);
      }
    }

    System.out.println("\nTabulation:");
    System.out.println(question.getQuestionPrompt() + "\n");
    for (ResponseCorrectAnswer responseCorrectAnswer : userResponses) {
      for (String response : responseCorrectAnswer.getResponses()) {
        System.out.println(response);
      }
    }
  }

  public void tabulateValidDate(List<ResponseCorrectAnswer> userResponses, ValidDate question) {
    Map<String, Integer> responsesWithCount = new HashMap<>();

    System.out.println("\nResponses:");
    for (ResponseCorrectAnswer responseCorrectAnswer : userResponses) {
      String userResponseString = String.join(",", responseCorrectAnswer.getResponses());
      System.out.println(userResponseString);

      for (String response : responseCorrectAnswer.getResponses()) {
        responsesWithCount.putIfAbsent(response, 0);
      }

      for (String response : responseCorrectAnswer.getResponses()) {
        responsesWithCount.put(response, responsesWithCount.get(response) + 1);
      }
    }

    System.out.println("\nTabulation:");
    System.out.println(question.getQuestionPrompt());
    for (String userResponse : responsesWithCount.keySet()) {
      System.out.println(userResponse);
      System.out.println(responsesWithCount.get(userResponse) + "\n");
    }
  }

  public void tabulateMatching(List<ResponseCorrectAnswer> userResponses, Matching question) {
    displayMatchingQuestions(question);
    Map<String, Integer> responsesWithCount = new HashMap<>();
    List<String> letterNumberResponseCombos;

    System.out.println("\nResponses:");
    for (ResponseCorrectAnswer responseCorrectAnswer : userResponses) {
      String userResponseString = String.join(",", responseCorrectAnswer.getResponses());
      responsesWithCount.putIfAbsent(userResponseString, 0);

      String commaResponse = responseCorrectAnswer.getResponses().get(0);
      letterNumberResponseCombos = Arrays.asList(commaResponse.split(","));
      for (String letterNumCombo : letterNumberResponseCombos) {
        System.out.println(letterNumCombo);
      }
      System.out.println();
      responsesWithCount.put(userResponseString, responsesWithCount.get(userResponseString) + 1);
    }

    System.out.println("\nTabulation:");
    System.out.println(question.getQuestionPrompt());
    displayMatchingQuestions(question);
    for (String userResponse : responsesWithCount.keySet()) {
      System.out.println("\n" + responsesWithCount.get(userResponse));
      letterNumberResponseCombos = Arrays.asList(userResponse.split(","));
      for (String letterNum : letterNumberResponseCombos) {
        System.out.println(letterNum);
      }
      System.out.println();
    }
  }

  public void displayMatchingQuestions(Matching question) {
    char letterChoice = 'A';
    int i = 1;
    int rightOptionIndex = 0;
    for (String answerChoice : question.getLeftSideAnswerChoices()) {
      System.out.printf("%s) %-15s   %s) %s%n", letterChoice, answerChoice, i, question.getRightSideAnswerChoices().get(rightOptionIndex));
      letterChoice++;
      i++;
      rightOptionIndex++;
    }
  }

  public void saveResponses(String type) {
    if (type.equals("survey")) {
      SerializationHelper.serialize(ResponseSet.class, responseSet, "survey_responses" + File.separator, getName() + "Response" + ".ser");
    } else {
      SerializationHelper.serialize(ResponseSet.class, responseSet, "test_responses" + File.separator, getName() + "Response" + ".ser");
    }
  }

  public void addResponseSet(ResponseSet responseSet) {
    responseSets.add(responseSet);
  }

  public List<ResponseSet> getResponseSets() {
    return responseSets;
  }
}
